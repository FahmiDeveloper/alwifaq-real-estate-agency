package com.alwifaq.agency.web.rest;

import static com.alwifaq.agency.domain.InquiryAsserts.*;
import static com.alwifaq.agency.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.alwifaq.agency.IntegrationTest;
import com.alwifaq.agency.domain.Client;
import com.alwifaq.agency.domain.Inquiry;
import com.alwifaq.agency.domain.Property;
import com.alwifaq.agency.domain.User;
import com.alwifaq.agency.domain.enumeration.InquirySource;
import com.alwifaq.agency.domain.enumeration.InquiryStatus;
import com.alwifaq.agency.repository.InquiryRepository;
import com.alwifaq.agency.repository.UserRepository;
import com.alwifaq.agency.service.InquiryService;
import com.alwifaq.agency.service.dto.InquiryDTO;
import com.alwifaq.agency.service.mapper.InquiryMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link InquiryResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class InquiryResourceIT {

    private static final String DEFAULT_MESSAGE = "AAAAAAAAAA";
    private static final String UPDATED_MESSAGE = "BBBBBBBBBB";

    private static final InquirySource DEFAULT_SOURCE = InquirySource.WEBSITE;
    private static final InquirySource UPDATED_SOURCE = InquirySource.PHONE;

    private static final InquiryStatus DEFAULT_STATUS = InquiryStatus.NEW;
    private static final InquiryStatus UPDATED_STATUS = InquiryStatus.IN_PROGRESS;

    private static final String DEFAULT_PRIVATE_NOTE = "AAAAAAAAAA";
    private static final String UPDATED_PRIVATE_NOTE = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/inquiries";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private InquiryRepository inquiryRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private InquiryRepository inquiryRepositoryMock;

    @Autowired
    private InquiryMapper inquiryMapper;

    @Mock
    private InquiryService inquiryServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restInquiryMockMvc;

    private Inquiry inquiry;

    private Inquiry insertedInquiry;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Inquiry createEntity(EntityManager em) {
        Inquiry inquiry = new Inquiry()
            .message(DEFAULT_MESSAGE)
            .source(DEFAULT_SOURCE)
            .status(DEFAULT_STATUS)
            .privateNote(DEFAULT_PRIVATE_NOTE)
            .createdAt(DEFAULT_CREATED_AT);
        // Add required entity
        Client client;
        if (TestUtil.findAll(em, Client.class).isEmpty()) {
            client = ClientResourceIT.createEntity();
            em.persist(client);
            em.flush();
        } else {
            client = TestUtil.findAll(em, Client.class).get(0);
        }
        inquiry.setClient(client);
        return inquiry;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Inquiry createUpdatedEntity(EntityManager em) {
        Inquiry updatedInquiry = new Inquiry()
            .message(UPDATED_MESSAGE)
            .source(UPDATED_SOURCE)
            .status(UPDATED_STATUS)
            .privateNote(UPDATED_PRIVATE_NOTE)
            .createdAt(UPDATED_CREATED_AT);
        // Add required entity
        Client client;
        if (TestUtil.findAll(em, Client.class).isEmpty()) {
            client = ClientResourceIT.createUpdatedEntity();
            em.persist(client);
            em.flush();
        } else {
            client = TestUtil.findAll(em, Client.class).get(0);
        }
        updatedInquiry.setClient(client);
        return updatedInquiry;
    }

    @BeforeEach
    void initTest() {
        inquiry = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedInquiry != null) {
            inquiryRepository.delete(insertedInquiry);
            insertedInquiry = null;
        }
    }

    @Test
    @Transactional
    void createInquiry() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Inquiry
        InquiryDTO inquiryDTO = inquiryMapper.toDto(inquiry);
        var returnedInquiryDTO = om.readValue(
            restInquiryMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inquiryDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            InquiryDTO.class
        );

        // Validate the Inquiry in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedInquiry = inquiryMapper.toEntity(returnedInquiryDTO);
        assertInquiryUpdatableFieldsEquals(returnedInquiry, getPersistedInquiry(returnedInquiry));

        insertedInquiry = returnedInquiry;
    }

    @Test
    @Transactional
    void createInquiryWithExistingId() throws Exception {
        // Create the Inquiry with an existing ID
        inquiry.setId(1L);
        InquiryDTO inquiryDTO = inquiryMapper.toDto(inquiry);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restInquiryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inquiryDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Inquiry in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkSourceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        inquiry.setSource(null);

        // Create the Inquiry, which fails.
        InquiryDTO inquiryDTO = inquiryMapper.toDto(inquiry);

        restInquiryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inquiryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        inquiry.setStatus(null);

        // Create the Inquiry, which fails.
        InquiryDTO inquiryDTO = inquiryMapper.toDto(inquiry);

        restInquiryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inquiryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCreatedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        inquiry.setCreatedAt(null);

        // Create the Inquiry, which fails.
        InquiryDTO inquiryDTO = inquiryMapper.toDto(inquiry);

        restInquiryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inquiryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllInquiries() throws Exception {
        // Initialize the database
        insertedInquiry = inquiryRepository.saveAndFlush(inquiry);

        // Get all the inquiryList
        restInquiryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(inquiry.getId().intValue())))
            .andExpect(jsonPath("$.[*].message").value(hasItem(DEFAULT_MESSAGE)))
            .andExpect(jsonPath("$.[*].source").value(hasItem(DEFAULT_SOURCE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].privateNote").value(hasItem(DEFAULT_PRIVATE_NOTE)))
            .andExpect(jsonPath("$.[*].createdAt").value(hasItem(DEFAULT_CREATED_AT.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllInquiriesWithEagerRelationshipsIsEnabled() throws Exception {
        when(inquiryServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restInquiryMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(inquiryServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllInquiriesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(inquiryServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restInquiryMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(inquiryRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getInquiry() throws Exception {
        // Initialize the database
        insertedInquiry = inquiryRepository.saveAndFlush(inquiry);

        // Get the inquiry
        restInquiryMockMvc
            .perform(get(ENTITY_API_URL_ID, inquiry.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(inquiry.getId().intValue()))
            .andExpect(jsonPath("$.message").value(DEFAULT_MESSAGE))
            .andExpect(jsonPath("$.source").value(DEFAULT_SOURCE.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.privateNote").value(DEFAULT_PRIVATE_NOTE))
            .andExpect(jsonPath("$.createdAt").value(DEFAULT_CREATED_AT.toString()));
    }

    @Test
    @Transactional
    void getInquiriesByIdFiltering() throws Exception {
        // Initialize the database
        insertedInquiry = inquiryRepository.saveAndFlush(inquiry);

        Long id = inquiry.getId();

        defaultInquiryFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultInquiryFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultInquiryFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllInquiriesBySourceIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedInquiry = inquiryRepository.saveAndFlush(inquiry);

        // Get all the inquiryList where source equals to
        defaultInquiryFiltering("source.equals=" + DEFAULT_SOURCE, "source.equals=" + UPDATED_SOURCE);
    }

    @Test
    @Transactional
    void getAllInquiriesBySourceIsInShouldWork() throws Exception {
        // Initialize the database
        insertedInquiry = inquiryRepository.saveAndFlush(inquiry);

        // Get all the inquiryList where source in
        defaultInquiryFiltering("source.in=" + DEFAULT_SOURCE + "," + UPDATED_SOURCE, "source.in=" + UPDATED_SOURCE);
    }

    @Test
    @Transactional
    void getAllInquiriesBySourceIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedInquiry = inquiryRepository.saveAndFlush(inquiry);

        // Get all the inquiryList where source is not null
        defaultInquiryFiltering("source.specified=true", "source.specified=false");
    }

    @Test
    @Transactional
    void getAllInquiriesByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedInquiry = inquiryRepository.saveAndFlush(inquiry);

        // Get all the inquiryList where status equals to
        defaultInquiryFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllInquiriesByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedInquiry = inquiryRepository.saveAndFlush(inquiry);

        // Get all the inquiryList where status in
        defaultInquiryFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllInquiriesByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedInquiry = inquiryRepository.saveAndFlush(inquiry);

        // Get all the inquiryList where status is not null
        defaultInquiryFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllInquiriesByCreatedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedInquiry = inquiryRepository.saveAndFlush(inquiry);

        // Get all the inquiryList where createdAt equals to
        defaultInquiryFiltering("createdAt.equals=" + DEFAULT_CREATED_AT, "createdAt.equals=" + UPDATED_CREATED_AT);
    }

    @Test
    @Transactional
    void getAllInquiriesByCreatedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedInquiry = inquiryRepository.saveAndFlush(inquiry);

        // Get all the inquiryList where createdAt in
        defaultInquiryFiltering("createdAt.in=" + DEFAULT_CREATED_AT + "," + UPDATED_CREATED_AT, "createdAt.in=" + UPDATED_CREATED_AT);
    }

    @Test
    @Transactional
    void getAllInquiriesByCreatedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedInquiry = inquiryRepository.saveAndFlush(inquiry);

        // Get all the inquiryList where createdAt is not null
        defaultInquiryFiltering("createdAt.specified=true", "createdAt.specified=false");
    }

    @Test
    @Transactional
    void getAllInquiriesByClientIsEqualToSomething() throws Exception {
        Client client;
        if (TestUtil.findAll(em, Client.class).isEmpty()) {
            inquiryRepository.saveAndFlush(inquiry);
            client = ClientResourceIT.createEntity();
        } else {
            client = TestUtil.findAll(em, Client.class).get(0);
        }
        em.persist(client);
        em.flush();
        inquiry.setClient(client);
        inquiryRepository.saveAndFlush(inquiry);
        Long clientId = client.getId();
        // Get all the inquiryList where client equals to clientId
        defaultInquiryShouldBeFound("clientId.equals=" + clientId);

        // Get all the inquiryList where client equals to (clientId + 1)
        defaultInquiryShouldNotBeFound("clientId.equals=" + (clientId + 1));
    }

    @Test
    @Transactional
    void getAllInquiriesByPropertyIsEqualToSomething() throws Exception {
        Property property;
        if (TestUtil.findAll(em, Property.class).isEmpty()) {
            inquiryRepository.saveAndFlush(inquiry);
            property = PropertyResourceIT.createEntity(em);
        } else {
            property = TestUtil.findAll(em, Property.class).get(0);
        }
        em.persist(property);
        em.flush();
        inquiry.setProperty(property);
        inquiryRepository.saveAndFlush(inquiry);
        Long propertyId = property.getId();
        // Get all the inquiryList where property equals to propertyId
        defaultInquiryShouldBeFound("propertyId.equals=" + propertyId);

        // Get all the inquiryList where property equals to (propertyId + 1)
        defaultInquiryShouldNotBeFound("propertyId.equals=" + (propertyId + 1));
    }

    @Test
    @Transactional
    void getAllInquiriesByEnteredByIsEqualToSomething() throws Exception {
        User enteredBy;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            inquiryRepository.saveAndFlush(inquiry);
            enteredBy = UserResourceIT.createEntity();
        } else {
            enteredBy = TestUtil.findAll(em, User.class).get(0);
        }
        em.persist(enteredBy);
        em.flush();
        inquiry.setEnteredBy(enteredBy);
        inquiryRepository.saveAndFlush(inquiry);
        Long enteredById = enteredBy.getId();
        // Get all the inquiryList where enteredBy equals to enteredById
        defaultInquiryShouldBeFound("enteredById.equals=" + enteredById);

        // Get all the inquiryList where enteredBy equals to (enteredById + 1)
        defaultInquiryShouldNotBeFound("enteredById.equals=" + (enteredById + 1));
    }

    @Test
    @Transactional
    void getAllInquiriesByProcessedByIsEqualToSomething() throws Exception {
        User processedBy;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            inquiryRepository.saveAndFlush(inquiry);
            processedBy = UserResourceIT.createEntity();
        } else {
            processedBy = TestUtil.findAll(em, User.class).get(0);
        }
        em.persist(processedBy);
        em.flush();
        inquiry.setProcessedBy(processedBy);
        inquiryRepository.saveAndFlush(inquiry);
        Long processedById = processedBy.getId();
        // Get all the inquiryList where processedBy equals to processedById
        defaultInquiryShouldBeFound("processedById.equals=" + processedById);

        // Get all the inquiryList where processedBy equals to (processedById + 1)
        defaultInquiryShouldNotBeFound("processedById.equals=" + (processedById + 1));
    }

    private void defaultInquiryFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultInquiryShouldBeFound(shouldBeFound);
        defaultInquiryShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultInquiryShouldBeFound(String filter) throws Exception {
        restInquiryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(inquiry.getId().intValue())))
            .andExpect(jsonPath("$.[*].message").value(hasItem(DEFAULT_MESSAGE)))
            .andExpect(jsonPath("$.[*].source").value(hasItem(DEFAULT_SOURCE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].privateNote").value(hasItem(DEFAULT_PRIVATE_NOTE)))
            .andExpect(jsonPath("$.[*].createdAt").value(hasItem(DEFAULT_CREATED_AT.toString())));

        // Check, that the count call also returns 1
        restInquiryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultInquiryShouldNotBeFound(String filter) throws Exception {
        restInquiryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restInquiryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingInquiry() throws Exception {
        // Get the inquiry
        restInquiryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingInquiry() throws Exception {
        // Initialize the database
        insertedInquiry = inquiryRepository.saveAndFlush(inquiry);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the inquiry
        Inquiry updatedInquiry = inquiryRepository.findById(inquiry.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedInquiry are not directly saved in db
        em.detach(updatedInquiry);
        updatedInquiry
            .message(UPDATED_MESSAGE)
            .source(UPDATED_SOURCE)
            .status(UPDATED_STATUS)
            .privateNote(UPDATED_PRIVATE_NOTE)
            .createdAt(UPDATED_CREATED_AT);
        InquiryDTO inquiryDTO = inquiryMapper.toDto(updatedInquiry);

        restInquiryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, inquiryDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inquiryDTO))
            )
            .andExpect(status().isOk());

        // Validate the Inquiry in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedInquiryToMatchAllProperties(updatedInquiry);
    }

    @Test
    @Transactional
    void putNonExistingInquiry() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inquiry.setId(longCount.incrementAndGet());

        // Create the Inquiry
        InquiryDTO inquiryDTO = inquiryMapper.toDto(inquiry);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restInquiryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, inquiryDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inquiryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Inquiry in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchInquiry() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inquiry.setId(longCount.incrementAndGet());

        // Create the Inquiry
        InquiryDTO inquiryDTO = inquiryMapper.toDto(inquiry);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInquiryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(inquiryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Inquiry in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamInquiry() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inquiry.setId(longCount.incrementAndGet());

        // Create the Inquiry
        InquiryDTO inquiryDTO = inquiryMapper.toDto(inquiry);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInquiryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inquiryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Inquiry in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateInquiryWithPatch() throws Exception {
        // Initialize the database
        insertedInquiry = inquiryRepository.saveAndFlush(inquiry);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the inquiry using partial update
        Inquiry partialUpdatedInquiry = new Inquiry();
        partialUpdatedInquiry.setId(inquiry.getId());

        partialUpdatedInquiry.source(UPDATED_SOURCE).status(UPDATED_STATUS).privateNote(UPDATED_PRIVATE_NOTE);

        restInquiryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedInquiry.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedInquiry))
            )
            .andExpect(status().isOk());

        // Validate the Inquiry in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertInquiryUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedInquiry, inquiry), getPersistedInquiry(inquiry));
    }

    @Test
    @Transactional
    void fullUpdateInquiryWithPatch() throws Exception {
        // Initialize the database
        insertedInquiry = inquiryRepository.saveAndFlush(inquiry);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the inquiry using partial update
        Inquiry partialUpdatedInquiry = new Inquiry();
        partialUpdatedInquiry.setId(inquiry.getId());

        partialUpdatedInquiry
            .message(UPDATED_MESSAGE)
            .source(UPDATED_SOURCE)
            .status(UPDATED_STATUS)
            .privateNote(UPDATED_PRIVATE_NOTE)
            .createdAt(UPDATED_CREATED_AT);

        restInquiryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedInquiry.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedInquiry))
            )
            .andExpect(status().isOk());

        // Validate the Inquiry in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertInquiryUpdatableFieldsEquals(partialUpdatedInquiry, getPersistedInquiry(partialUpdatedInquiry));
    }

    @Test
    @Transactional
    void patchNonExistingInquiry() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inquiry.setId(longCount.incrementAndGet());

        // Create the Inquiry
        InquiryDTO inquiryDTO = inquiryMapper.toDto(inquiry);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restInquiryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, inquiryDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(inquiryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Inquiry in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchInquiry() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inquiry.setId(longCount.incrementAndGet());

        // Create the Inquiry
        InquiryDTO inquiryDTO = inquiryMapper.toDto(inquiry);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInquiryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(inquiryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Inquiry in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamInquiry() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inquiry.setId(longCount.incrementAndGet());

        // Create the Inquiry
        InquiryDTO inquiryDTO = inquiryMapper.toDto(inquiry);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInquiryMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(inquiryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Inquiry in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteInquiry() throws Exception {
        // Initialize the database
        insertedInquiry = inquiryRepository.saveAndFlush(inquiry);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the inquiry
        restInquiryMockMvc
            .perform(delete(ENTITY_API_URL_ID, inquiry.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return inquiryRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected Inquiry getPersistedInquiry(Inquiry inquiry) {
        return inquiryRepository.findById(inquiry.getId()).orElseThrow();
    }

    protected void assertPersistedInquiryToMatchAllProperties(Inquiry expectedInquiry) {
        assertInquiryAllPropertiesEquals(expectedInquiry, getPersistedInquiry(expectedInquiry));
    }

    protected void assertPersistedInquiryToMatchUpdatableProperties(Inquiry expectedInquiry) {
        assertInquiryAllUpdatablePropertiesEquals(expectedInquiry, getPersistedInquiry(expectedInquiry));
    }
}
