package com.alwifaq.agency.web.rest;

import static com.alwifaq.agency.domain.PropertyAsserts.*;
import static com.alwifaq.agency.web.rest.TestUtil.createUpdateProxyForBean;
import static com.alwifaq.agency.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.alwifaq.agency.IntegrationTest;
import com.alwifaq.agency.domain.Amenity;
import com.alwifaq.agency.domain.City;
import com.alwifaq.agency.domain.District;
import com.alwifaq.agency.domain.Property;
import com.alwifaq.agency.domain.User;
import com.alwifaq.agency.domain.enumeration.AvailabilityStatus;
import com.alwifaq.agency.domain.enumeration.OfferType;
import com.alwifaq.agency.domain.enumeration.PropertyType;
import com.alwifaq.agency.domain.enumeration.PublicationStatus;
import com.alwifaq.agency.repository.PropertyRepository;
import com.alwifaq.agency.repository.UserRepository;
import com.alwifaq.agency.service.PropertyService;
import com.alwifaq.agency.service.dto.PropertyDTO;
import com.alwifaq.agency.service.mapper.PropertyMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link PropertyResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class PropertyResourceIT {

    private static final String DEFAULT_REFERENCE = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE = "BBBBBBBBBB";

    private static final String DEFAULT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_TITLE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final OfferType DEFAULT_OFFER_TYPE = OfferType.SALE;
    private static final OfferType UPDATED_OFFER_TYPE = OfferType.RENTAL;

    private static final PropertyType DEFAULT_PROPERTY_TYPE = PropertyType.APARTMENT;
    private static final PropertyType UPDATED_PROPERTY_TYPE = PropertyType.STUDIO;

    private static final BigDecimal DEFAULT_PRICE = new BigDecimal(0);
    private static final BigDecimal UPDATED_PRICE = new BigDecimal(1);
    private static final BigDecimal SMALLER_PRICE = new BigDecimal(0 - 1);

    private static final Double DEFAULT_AREA = 0D;
    private static final Double UPDATED_AREA = 1D;
    private static final Double SMALLER_AREA = 0D - 1D;

    private static final Integer DEFAULT_BEDROOM_COUNT = 0;
    private static final Integer UPDATED_BEDROOM_COUNT = 1;
    private static final Integer SMALLER_BEDROOM_COUNT = 0 - 1;

    private static final String DEFAULT_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS = "BBBBBBBBBB";

    private static final Double DEFAULT_LATITUDE = -90D;
    private static final Double UPDATED_LATITUDE = -89D;
    private static final Double SMALLER_LATITUDE = -90D - 1D;

    private static final Double DEFAULT_LONGITUDE = -180D;
    private static final Double UPDATED_LONGITUDE = -179D;
    private static final Double SMALLER_LONGITUDE = -180D - 1D;

    private static final PublicationStatus DEFAULT_PUBLICATION_STATUS = PublicationStatus.DRAFT;
    private static final PublicationStatus UPDATED_PUBLICATION_STATUS = PublicationStatus.PUBLISHED;

    private static final AvailabilityStatus DEFAULT_AVAILABILITY_STATUS = AvailabilityStatus.AVAILABLE;
    private static final AvailabilityStatus UPDATED_AVAILABILITY_STATUS = AvailabilityStatus.RESERVED;

    private static final Boolean DEFAULT_FEATURED = false;
    private static final Boolean UPDATED_FEATURED = true;

    private static final Integer DEFAULT_VIEW_COUNT = 0;
    private static final Integer UPDATED_VIEW_COUNT = 1;
    private static final Integer SMALLER_VIEW_COUNT = 0 - 1;

    private static final Instant DEFAULT_CREATED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_PUBLISHED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_PUBLISHED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_UPDATED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_UPDATED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/properties";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private PropertyRepository propertyRepositoryMock;

    @Autowired
    private PropertyMapper propertyMapper;

    @Mock
    private PropertyService propertyServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPropertyMockMvc;

    private Property property;

    private Property insertedProperty;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Property createEntity(EntityManager em) {
        Property property = new Property()
            .reference(DEFAULT_REFERENCE)
            .title(DEFAULT_TITLE)
            .description(DEFAULT_DESCRIPTION)
            .offerType(DEFAULT_OFFER_TYPE)
            .propertyType(DEFAULT_PROPERTY_TYPE)
            .price(DEFAULT_PRICE)
            .area(DEFAULT_AREA)
            .bedroomCount(DEFAULT_BEDROOM_COUNT)
            .address(DEFAULT_ADDRESS)
            .latitude(DEFAULT_LATITUDE)
            .longitude(DEFAULT_LONGITUDE)
            .publicationStatus(DEFAULT_PUBLICATION_STATUS)
            .availabilityStatus(DEFAULT_AVAILABILITY_STATUS)
            .featured(DEFAULT_FEATURED)
            .viewCount(DEFAULT_VIEW_COUNT)
            .createdAt(DEFAULT_CREATED_AT)
            .publishedAt(DEFAULT_PUBLISHED_AT)
            .updatedAt(DEFAULT_UPDATED_AT);
        // Add required entity
        City city;
        if (TestUtil.findAll(em, City.class).isEmpty()) {
            city = CityResourceIT.createEntity();
            em.persist(city);
            em.flush();
        } else {
            city = TestUtil.findAll(em, City.class).get(0);
        }
        property.setCity(city);
        return property;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Property createUpdatedEntity(EntityManager em) {
        Property updatedProperty = new Property()
            .reference(UPDATED_REFERENCE)
            .title(UPDATED_TITLE)
            .description(UPDATED_DESCRIPTION)
            .offerType(UPDATED_OFFER_TYPE)
            .propertyType(UPDATED_PROPERTY_TYPE)
            .price(UPDATED_PRICE)
            .area(UPDATED_AREA)
            .bedroomCount(UPDATED_BEDROOM_COUNT)
            .address(UPDATED_ADDRESS)
            .latitude(UPDATED_LATITUDE)
            .longitude(UPDATED_LONGITUDE)
            .publicationStatus(UPDATED_PUBLICATION_STATUS)
            .availabilityStatus(UPDATED_AVAILABILITY_STATUS)
            .featured(UPDATED_FEATURED)
            .viewCount(UPDATED_VIEW_COUNT)
            .createdAt(UPDATED_CREATED_AT)
            .publishedAt(UPDATED_PUBLISHED_AT)
            .updatedAt(UPDATED_UPDATED_AT);
        // Add required entity
        City city;
        if (TestUtil.findAll(em, City.class).isEmpty()) {
            city = CityResourceIT.createUpdatedEntity();
            em.persist(city);
            em.flush();
        } else {
            city = TestUtil.findAll(em, City.class).get(0);
        }
        updatedProperty.setCity(city);
        return updatedProperty;
    }

    @BeforeEach
    void initTest() {
        property = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedProperty != null) {
            propertyRepository.delete(insertedProperty);
            insertedProperty = null;
        }
    }

    @Test
    @Transactional
    void createProperty() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Property
        PropertyDTO propertyDTO = propertyMapper.toDto(property);
        var returnedPropertyDTO = om.readValue(
            restPropertyMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(propertyDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            PropertyDTO.class
        );

        // Validate the Property in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProperty = propertyMapper.toEntity(returnedPropertyDTO);
        assertPropertyUpdatableFieldsEquals(returnedProperty, getPersistedProperty(returnedProperty));

        insertedProperty = returnedProperty;
    }

    @Test
    @Transactional
    void createPropertyWithExistingId() throws Exception {
        // Create the Property with an existing ID
        property.setId(1L);
        PropertyDTO propertyDTO = propertyMapper.toDto(property);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restPropertyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(propertyDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Property in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkTitleIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        property.setTitle(null);

        // Create the Property, which fails.
        PropertyDTO propertyDTO = propertyMapper.toDto(property);

        restPropertyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(propertyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkOfferTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        property.setOfferType(null);

        // Create the Property, which fails.
        PropertyDTO propertyDTO = propertyMapper.toDto(property);

        restPropertyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(propertyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPropertyTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        property.setPropertyType(null);

        // Create the Property, which fails.
        PropertyDTO propertyDTO = propertyMapper.toDto(property);

        restPropertyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(propertyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPriceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        property.setPrice(null);

        // Create the Property, which fails.
        PropertyDTO propertyDTO = propertyMapper.toDto(property);

        restPropertyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(propertyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPublicationStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        property.setPublicationStatus(null);

        // Create the Property, which fails.
        PropertyDTO propertyDTO = propertyMapper.toDto(property);

        restPropertyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(propertyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkAvailabilityStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        property.setAvailabilityStatus(null);

        // Create the Property, which fails.
        PropertyDTO propertyDTO = propertyMapper.toDto(property);

        restPropertyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(propertyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFeaturedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        property.setFeatured(null);

        // Create the Property, which fails.
        PropertyDTO propertyDTO = propertyMapper.toDto(property);

        restPropertyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(propertyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkViewCountIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        property.setViewCount(null);

        // Create the Property, which fails.
        PropertyDTO propertyDTO = propertyMapper.toDto(property);

        restPropertyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(propertyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCreatedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        property.setCreatedAt(null);

        // Create the Property, which fails.
        PropertyDTO propertyDTO = propertyMapper.toDto(property);

        restPropertyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(propertyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllProperties() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList
        restPropertyMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(property.getId().intValue())))
            .andExpect(jsonPath("$.[*].reference").value(hasItem(DEFAULT_REFERENCE)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].offerType").value(hasItem(DEFAULT_OFFER_TYPE.toString())))
            .andExpect(jsonPath("$.[*].propertyType").value(hasItem(DEFAULT_PROPERTY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].price").value(hasItem(sameNumber(DEFAULT_PRICE))))
            .andExpect(jsonPath("$.[*].area").value(hasItem(DEFAULT_AREA)))
            .andExpect(jsonPath("$.[*].bedroomCount").value(hasItem(DEFAULT_BEDROOM_COUNT)))
            .andExpect(jsonPath("$.[*].address").value(hasItem(DEFAULT_ADDRESS)))
            .andExpect(jsonPath("$.[*].latitude").value(hasItem(DEFAULT_LATITUDE)))
            .andExpect(jsonPath("$.[*].longitude").value(hasItem(DEFAULT_LONGITUDE)))
            .andExpect(jsonPath("$.[*].publicationStatus").value(hasItem(DEFAULT_PUBLICATION_STATUS.toString())))
            .andExpect(jsonPath("$.[*].availabilityStatus").value(hasItem(DEFAULT_AVAILABILITY_STATUS.toString())))
            .andExpect(jsonPath("$.[*].featured").value(hasItem(DEFAULT_FEATURED)))
            .andExpect(jsonPath("$.[*].viewCount").value(hasItem(DEFAULT_VIEW_COUNT)))
            .andExpect(jsonPath("$.[*].createdAt").value(hasItem(DEFAULT_CREATED_AT.toString())))
            .andExpect(jsonPath("$.[*].publishedAt").value(hasItem(DEFAULT_PUBLISHED_AT.toString())))
            .andExpect(jsonPath("$.[*].updatedAt").value(hasItem(DEFAULT_UPDATED_AT.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllPropertiesWithEagerRelationshipsIsEnabled() throws Exception {
        when(propertyServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restPropertyMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(propertyServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllPropertiesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(propertyServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restPropertyMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(propertyRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getProperty() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get the property
        restPropertyMockMvc
            .perform(get(ENTITY_API_URL_ID, property.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(property.getId().intValue()))
            .andExpect(jsonPath("$.reference").value(DEFAULT_REFERENCE))
            .andExpect(jsonPath("$.title").value(DEFAULT_TITLE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.offerType").value(DEFAULT_OFFER_TYPE.toString()))
            .andExpect(jsonPath("$.propertyType").value(DEFAULT_PROPERTY_TYPE.toString()))
            .andExpect(jsonPath("$.price").value(sameNumber(DEFAULT_PRICE)))
            .andExpect(jsonPath("$.area").value(DEFAULT_AREA))
            .andExpect(jsonPath("$.bedroomCount").value(DEFAULT_BEDROOM_COUNT))
            .andExpect(jsonPath("$.address").value(DEFAULT_ADDRESS))
            .andExpect(jsonPath("$.latitude").value(DEFAULT_LATITUDE))
            .andExpect(jsonPath("$.longitude").value(DEFAULT_LONGITUDE))
            .andExpect(jsonPath("$.publicationStatus").value(DEFAULT_PUBLICATION_STATUS.toString()))
            .andExpect(jsonPath("$.availabilityStatus").value(DEFAULT_AVAILABILITY_STATUS.toString()))
            .andExpect(jsonPath("$.featured").value(DEFAULT_FEATURED))
            .andExpect(jsonPath("$.viewCount").value(DEFAULT_VIEW_COUNT))
            .andExpect(jsonPath("$.createdAt").value(DEFAULT_CREATED_AT.toString()))
            .andExpect(jsonPath("$.publishedAt").value(DEFAULT_PUBLISHED_AT.toString()))
            .andExpect(jsonPath("$.updatedAt").value(DEFAULT_UPDATED_AT.toString()));
    }

    @Test
    @Transactional
    void getPropertiesByIdFiltering() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        Long id = property.getId();

        defaultPropertyFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultPropertyFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultPropertyFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllPropertiesByReferenceIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where reference equals to
        defaultPropertyFiltering("reference.equals=" + DEFAULT_REFERENCE, "reference.equals=" + UPDATED_REFERENCE);
    }

    @Test
    @Transactional
    void getAllPropertiesByReferenceIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where reference in
        defaultPropertyFiltering("reference.in=" + DEFAULT_REFERENCE + "," + UPDATED_REFERENCE, "reference.in=" + UPDATED_REFERENCE);
    }

    @Test
    @Transactional
    void getAllPropertiesByReferenceIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where reference is not null
        defaultPropertyFiltering("reference.specified=true", "reference.specified=false");
    }

    @Test
    @Transactional
    void getAllPropertiesByReferenceContainsSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where reference contains
        defaultPropertyFiltering("reference.contains=" + DEFAULT_REFERENCE, "reference.contains=" + UPDATED_REFERENCE);
    }

    @Test
    @Transactional
    void getAllPropertiesByReferenceNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where reference does not contain
        defaultPropertyFiltering("reference.doesNotContain=" + UPDATED_REFERENCE, "reference.doesNotContain=" + DEFAULT_REFERENCE);
    }

    @Test
    @Transactional
    void getAllPropertiesByTitleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where title equals to
        defaultPropertyFiltering("title.equals=" + DEFAULT_TITLE, "title.equals=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllPropertiesByTitleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where title in
        defaultPropertyFiltering("title.in=" + DEFAULT_TITLE + "," + UPDATED_TITLE, "title.in=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllPropertiesByTitleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where title is not null
        defaultPropertyFiltering("title.specified=true", "title.specified=false");
    }

    @Test
    @Transactional
    void getAllPropertiesByTitleContainsSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where title contains
        defaultPropertyFiltering("title.contains=" + DEFAULT_TITLE, "title.contains=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllPropertiesByTitleNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where title does not contain
        defaultPropertyFiltering("title.doesNotContain=" + UPDATED_TITLE, "title.doesNotContain=" + DEFAULT_TITLE);
    }

    @Test
    @Transactional
    void getAllPropertiesByOfferTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where offerType equals to
        defaultPropertyFiltering("offerType.equals=" + DEFAULT_OFFER_TYPE, "offerType.equals=" + UPDATED_OFFER_TYPE);
    }

    @Test
    @Transactional
    void getAllPropertiesByOfferTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where offerType in
        defaultPropertyFiltering("offerType.in=" + DEFAULT_OFFER_TYPE + "," + UPDATED_OFFER_TYPE, "offerType.in=" + UPDATED_OFFER_TYPE);
    }

    @Test
    @Transactional
    void getAllPropertiesByOfferTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where offerType is not null
        defaultPropertyFiltering("offerType.specified=true", "offerType.specified=false");
    }

    @Test
    @Transactional
    void getAllPropertiesByPropertyTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where propertyType equals to
        defaultPropertyFiltering("propertyType.equals=" + DEFAULT_PROPERTY_TYPE, "propertyType.equals=" + UPDATED_PROPERTY_TYPE);
    }

    @Test
    @Transactional
    void getAllPropertiesByPropertyTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where propertyType in
        defaultPropertyFiltering(
            "propertyType.in=" + DEFAULT_PROPERTY_TYPE + "," + UPDATED_PROPERTY_TYPE,
            "propertyType.in=" + UPDATED_PROPERTY_TYPE
        );
    }

    @Test
    @Transactional
    void getAllPropertiesByPropertyTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where propertyType is not null
        defaultPropertyFiltering("propertyType.specified=true", "propertyType.specified=false");
    }

    @Test
    @Transactional
    void getAllPropertiesByPriceIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where price equals to
        defaultPropertyFiltering("price.equals=" + DEFAULT_PRICE, "price.equals=" + UPDATED_PRICE);
    }

    @Test
    @Transactional
    void getAllPropertiesByPriceIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where price in
        defaultPropertyFiltering("price.in=" + DEFAULT_PRICE + "," + UPDATED_PRICE, "price.in=" + UPDATED_PRICE);
    }

    @Test
    @Transactional
    void getAllPropertiesByPriceIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where price is not null
        defaultPropertyFiltering("price.specified=true", "price.specified=false");
    }

    @Test
    @Transactional
    void getAllPropertiesByPriceIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where price is greater than or equal to
        defaultPropertyFiltering("price.greaterThanOrEqual=" + DEFAULT_PRICE, "price.greaterThanOrEqual=" + UPDATED_PRICE);
    }

    @Test
    @Transactional
    void getAllPropertiesByPriceIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where price is less than or equal to
        defaultPropertyFiltering("price.lessThanOrEqual=" + DEFAULT_PRICE, "price.lessThanOrEqual=" + SMALLER_PRICE);
    }

    @Test
    @Transactional
    void getAllPropertiesByPriceIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where price is less than
        defaultPropertyFiltering("price.lessThan=" + UPDATED_PRICE, "price.lessThan=" + DEFAULT_PRICE);
    }

    @Test
    @Transactional
    void getAllPropertiesByPriceIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where price is greater than
        defaultPropertyFiltering("price.greaterThan=" + SMALLER_PRICE, "price.greaterThan=" + DEFAULT_PRICE);
    }

    @Test
    @Transactional
    void getAllPropertiesByAreaIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where area equals to
        defaultPropertyFiltering("area.equals=" + DEFAULT_AREA, "area.equals=" + UPDATED_AREA);
    }

    @Test
    @Transactional
    void getAllPropertiesByAreaIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where area in
        defaultPropertyFiltering("area.in=" + DEFAULT_AREA + "," + UPDATED_AREA, "area.in=" + UPDATED_AREA);
    }

    @Test
    @Transactional
    void getAllPropertiesByAreaIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where area is not null
        defaultPropertyFiltering("area.specified=true", "area.specified=false");
    }

    @Test
    @Transactional
    void getAllPropertiesByAreaIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where area is greater than or equal to
        defaultPropertyFiltering("area.greaterThanOrEqual=" + DEFAULT_AREA, "area.greaterThanOrEqual=" + UPDATED_AREA);
    }

    @Test
    @Transactional
    void getAllPropertiesByAreaIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where area is less than or equal to
        defaultPropertyFiltering("area.lessThanOrEqual=" + DEFAULT_AREA, "area.lessThanOrEqual=" + SMALLER_AREA);
    }

    @Test
    @Transactional
    void getAllPropertiesByAreaIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where area is less than
        defaultPropertyFiltering("area.lessThan=" + UPDATED_AREA, "area.lessThan=" + DEFAULT_AREA);
    }

    @Test
    @Transactional
    void getAllPropertiesByAreaIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where area is greater than
        defaultPropertyFiltering("area.greaterThan=" + SMALLER_AREA, "area.greaterThan=" + DEFAULT_AREA);
    }

    @Test
    @Transactional
    void getAllPropertiesByBedroomCountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where bedroomCount equals to
        defaultPropertyFiltering("bedroomCount.equals=" + DEFAULT_BEDROOM_COUNT, "bedroomCount.equals=" + UPDATED_BEDROOM_COUNT);
    }

    @Test
    @Transactional
    void getAllPropertiesByBedroomCountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where bedroomCount in
        defaultPropertyFiltering(
            "bedroomCount.in=" + DEFAULT_BEDROOM_COUNT + "," + UPDATED_BEDROOM_COUNT,
            "bedroomCount.in=" + UPDATED_BEDROOM_COUNT
        );
    }

    @Test
    @Transactional
    void getAllPropertiesByBedroomCountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where bedroomCount is not null
        defaultPropertyFiltering("bedroomCount.specified=true", "bedroomCount.specified=false");
    }

    @Test
    @Transactional
    void getAllPropertiesByBedroomCountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where bedroomCount is greater than or equal to
        defaultPropertyFiltering(
            "bedroomCount.greaterThanOrEqual=" + DEFAULT_BEDROOM_COUNT,
            "bedroomCount.greaterThanOrEqual=" + UPDATED_BEDROOM_COUNT
        );
    }

    @Test
    @Transactional
    void getAllPropertiesByBedroomCountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where bedroomCount is less than or equal to
        defaultPropertyFiltering(
            "bedroomCount.lessThanOrEqual=" + DEFAULT_BEDROOM_COUNT,
            "bedroomCount.lessThanOrEqual=" + SMALLER_BEDROOM_COUNT
        );
    }

    @Test
    @Transactional
    void getAllPropertiesByBedroomCountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where bedroomCount is less than
        defaultPropertyFiltering("bedroomCount.lessThan=" + UPDATED_BEDROOM_COUNT, "bedroomCount.lessThan=" + DEFAULT_BEDROOM_COUNT);
    }

    @Test
    @Transactional
    void getAllPropertiesByBedroomCountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where bedroomCount is greater than
        defaultPropertyFiltering("bedroomCount.greaterThan=" + SMALLER_BEDROOM_COUNT, "bedroomCount.greaterThan=" + DEFAULT_BEDROOM_COUNT);
    }

    @Test
    @Transactional
    void getAllPropertiesByAddressIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where address equals to
        defaultPropertyFiltering("address.equals=" + DEFAULT_ADDRESS, "address.equals=" + UPDATED_ADDRESS);
    }

    @Test
    @Transactional
    void getAllPropertiesByAddressIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where address in
        defaultPropertyFiltering("address.in=" + DEFAULT_ADDRESS + "," + UPDATED_ADDRESS, "address.in=" + UPDATED_ADDRESS);
    }

    @Test
    @Transactional
    void getAllPropertiesByAddressIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where address is not null
        defaultPropertyFiltering("address.specified=true", "address.specified=false");
    }

    @Test
    @Transactional
    void getAllPropertiesByAddressContainsSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where address contains
        defaultPropertyFiltering("address.contains=" + DEFAULT_ADDRESS, "address.contains=" + UPDATED_ADDRESS);
    }

    @Test
    @Transactional
    void getAllPropertiesByAddressNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where address does not contain
        defaultPropertyFiltering("address.doesNotContain=" + UPDATED_ADDRESS, "address.doesNotContain=" + DEFAULT_ADDRESS);
    }

    @Test
    @Transactional
    void getAllPropertiesByLatitudeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where latitude equals to
        defaultPropertyFiltering("latitude.equals=" + DEFAULT_LATITUDE, "latitude.equals=" + UPDATED_LATITUDE);
    }

    @Test
    @Transactional
    void getAllPropertiesByLatitudeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where latitude in
        defaultPropertyFiltering("latitude.in=" + DEFAULT_LATITUDE + "," + UPDATED_LATITUDE, "latitude.in=" + UPDATED_LATITUDE);
    }

    @Test
    @Transactional
    void getAllPropertiesByLatitudeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where latitude is not null
        defaultPropertyFiltering("latitude.specified=true", "latitude.specified=false");
    }

    @Test
    @Transactional
    void getAllPropertiesByLatitudeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where latitude is greater than or equal to
        defaultPropertyFiltering(
            "latitude.greaterThanOrEqual=" + DEFAULT_LATITUDE,
            "latitude.greaterThanOrEqual=" + (DEFAULT_LATITUDE + 1)
        );
    }

    @Test
    @Transactional
    void getAllPropertiesByLatitudeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where latitude is less than or equal to
        defaultPropertyFiltering("latitude.lessThanOrEqual=" + DEFAULT_LATITUDE, "latitude.lessThanOrEqual=" + SMALLER_LATITUDE);
    }

    @Test
    @Transactional
    void getAllPropertiesByLatitudeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where latitude is less than
        defaultPropertyFiltering("latitude.lessThan=" + (DEFAULT_LATITUDE + 1), "latitude.lessThan=" + DEFAULT_LATITUDE);
    }

    @Test
    @Transactional
    void getAllPropertiesByLatitudeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where latitude is greater than
        defaultPropertyFiltering("latitude.greaterThan=" + SMALLER_LATITUDE, "latitude.greaterThan=" + DEFAULT_LATITUDE);
    }

    @Test
    @Transactional
    void getAllPropertiesByLongitudeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where longitude equals to
        defaultPropertyFiltering("longitude.equals=" + DEFAULT_LONGITUDE, "longitude.equals=" + UPDATED_LONGITUDE);
    }

    @Test
    @Transactional
    void getAllPropertiesByLongitudeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where longitude in
        defaultPropertyFiltering("longitude.in=" + DEFAULT_LONGITUDE + "," + UPDATED_LONGITUDE, "longitude.in=" + UPDATED_LONGITUDE);
    }

    @Test
    @Transactional
    void getAllPropertiesByLongitudeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where longitude is not null
        defaultPropertyFiltering("longitude.specified=true", "longitude.specified=false");
    }

    @Test
    @Transactional
    void getAllPropertiesByLongitudeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where longitude is greater than or equal to
        defaultPropertyFiltering(
            "longitude.greaterThanOrEqual=" + DEFAULT_LONGITUDE,
            "longitude.greaterThanOrEqual=" + (DEFAULT_LONGITUDE + 1)
        );
    }

    @Test
    @Transactional
    void getAllPropertiesByLongitudeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where longitude is less than or equal to
        defaultPropertyFiltering("longitude.lessThanOrEqual=" + DEFAULT_LONGITUDE, "longitude.lessThanOrEqual=" + SMALLER_LONGITUDE);
    }

    @Test
    @Transactional
    void getAllPropertiesByLongitudeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where longitude is less than
        defaultPropertyFiltering("longitude.lessThan=" + (DEFAULT_LONGITUDE + 1), "longitude.lessThan=" + DEFAULT_LONGITUDE);
    }

    @Test
    @Transactional
    void getAllPropertiesByLongitudeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where longitude is greater than
        defaultPropertyFiltering("longitude.greaterThan=" + SMALLER_LONGITUDE, "longitude.greaterThan=" + DEFAULT_LONGITUDE);
    }

    @Test
    @Transactional
    void getAllPropertiesByPublicationStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where publicationStatus equals to
        defaultPropertyFiltering(
            "publicationStatus.equals=" + DEFAULT_PUBLICATION_STATUS,
            "publicationStatus.equals=" + UPDATED_PUBLICATION_STATUS
        );
    }

    @Test
    @Transactional
    void getAllPropertiesByPublicationStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where publicationStatus in
        defaultPropertyFiltering(
            "publicationStatus.in=" + DEFAULT_PUBLICATION_STATUS + "," + UPDATED_PUBLICATION_STATUS,
            "publicationStatus.in=" + UPDATED_PUBLICATION_STATUS
        );
    }

    @Test
    @Transactional
    void getAllPropertiesByPublicationStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where publicationStatus is not null
        defaultPropertyFiltering("publicationStatus.specified=true", "publicationStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllPropertiesByAvailabilityStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where availabilityStatus equals to
        defaultPropertyFiltering(
            "availabilityStatus.equals=" + DEFAULT_AVAILABILITY_STATUS,
            "availabilityStatus.equals=" + UPDATED_AVAILABILITY_STATUS
        );
    }

    @Test
    @Transactional
    void getAllPropertiesByAvailabilityStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where availabilityStatus in
        defaultPropertyFiltering(
            "availabilityStatus.in=" + DEFAULT_AVAILABILITY_STATUS + "," + UPDATED_AVAILABILITY_STATUS,
            "availabilityStatus.in=" + UPDATED_AVAILABILITY_STATUS
        );
    }

    @Test
    @Transactional
    void getAllPropertiesByAvailabilityStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where availabilityStatus is not null
        defaultPropertyFiltering("availabilityStatus.specified=true", "availabilityStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllPropertiesByFeaturedIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where featured equals to
        defaultPropertyFiltering("featured.equals=" + DEFAULT_FEATURED, "featured.equals=" + UPDATED_FEATURED);
    }

    @Test
    @Transactional
    void getAllPropertiesByFeaturedIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where featured in
        defaultPropertyFiltering("featured.in=" + DEFAULT_FEATURED + "," + UPDATED_FEATURED, "featured.in=" + UPDATED_FEATURED);
    }

    @Test
    @Transactional
    void getAllPropertiesByFeaturedIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where featured is not null
        defaultPropertyFiltering("featured.specified=true", "featured.specified=false");
    }

    @Test
    @Transactional
    void getAllPropertiesByViewCountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where viewCount equals to
        defaultPropertyFiltering("viewCount.equals=" + DEFAULT_VIEW_COUNT, "viewCount.equals=" + UPDATED_VIEW_COUNT);
    }

    @Test
    @Transactional
    void getAllPropertiesByViewCountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where viewCount in
        defaultPropertyFiltering("viewCount.in=" + DEFAULT_VIEW_COUNT + "," + UPDATED_VIEW_COUNT, "viewCount.in=" + UPDATED_VIEW_COUNT);
    }

    @Test
    @Transactional
    void getAllPropertiesByViewCountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where viewCount is not null
        defaultPropertyFiltering("viewCount.specified=true", "viewCount.specified=false");
    }

    @Test
    @Transactional
    void getAllPropertiesByViewCountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where viewCount is greater than or equal to
        defaultPropertyFiltering(
            "viewCount.greaterThanOrEqual=" + DEFAULT_VIEW_COUNT,
            "viewCount.greaterThanOrEqual=" + UPDATED_VIEW_COUNT
        );
    }

    @Test
    @Transactional
    void getAllPropertiesByViewCountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where viewCount is less than or equal to
        defaultPropertyFiltering("viewCount.lessThanOrEqual=" + DEFAULT_VIEW_COUNT, "viewCount.lessThanOrEqual=" + SMALLER_VIEW_COUNT);
    }

    @Test
    @Transactional
    void getAllPropertiesByViewCountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where viewCount is less than
        defaultPropertyFiltering("viewCount.lessThan=" + UPDATED_VIEW_COUNT, "viewCount.lessThan=" + DEFAULT_VIEW_COUNT);
    }

    @Test
    @Transactional
    void getAllPropertiesByViewCountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where viewCount is greater than
        defaultPropertyFiltering("viewCount.greaterThan=" + SMALLER_VIEW_COUNT, "viewCount.greaterThan=" + DEFAULT_VIEW_COUNT);
    }

    @Test
    @Transactional
    void getAllPropertiesByCreatedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where createdAt equals to
        defaultPropertyFiltering("createdAt.equals=" + DEFAULT_CREATED_AT, "createdAt.equals=" + UPDATED_CREATED_AT);
    }

    @Test
    @Transactional
    void getAllPropertiesByCreatedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where createdAt in
        defaultPropertyFiltering("createdAt.in=" + DEFAULT_CREATED_AT + "," + UPDATED_CREATED_AT, "createdAt.in=" + UPDATED_CREATED_AT);
    }

    @Test
    @Transactional
    void getAllPropertiesByCreatedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where createdAt is not null
        defaultPropertyFiltering("createdAt.specified=true", "createdAt.specified=false");
    }

    @Test
    @Transactional
    void getAllPropertiesByPublishedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where publishedAt equals to
        defaultPropertyFiltering("publishedAt.equals=" + DEFAULT_PUBLISHED_AT, "publishedAt.equals=" + UPDATED_PUBLISHED_AT);
    }

    @Test
    @Transactional
    void getAllPropertiesByPublishedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where publishedAt in
        defaultPropertyFiltering(
            "publishedAt.in=" + DEFAULT_PUBLISHED_AT + "," + UPDATED_PUBLISHED_AT,
            "publishedAt.in=" + UPDATED_PUBLISHED_AT
        );
    }

    @Test
    @Transactional
    void getAllPropertiesByPublishedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where publishedAt is not null
        defaultPropertyFiltering("publishedAt.specified=true", "publishedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllPropertiesByUpdatedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where updatedAt equals to
        defaultPropertyFiltering("updatedAt.equals=" + DEFAULT_UPDATED_AT, "updatedAt.equals=" + UPDATED_UPDATED_AT);
    }

    @Test
    @Transactional
    void getAllPropertiesByUpdatedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where updatedAt in
        defaultPropertyFiltering("updatedAt.in=" + DEFAULT_UPDATED_AT + "," + UPDATED_UPDATED_AT, "updatedAt.in=" + UPDATED_UPDATED_AT);
    }

    @Test
    @Transactional
    void getAllPropertiesByUpdatedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        // Get all the propertyList where updatedAt is not null
        defaultPropertyFiltering("updatedAt.specified=true", "updatedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllPropertiesByCityIsEqualToSomething() throws Exception {
        City city;
        if (TestUtil.findAll(em, City.class).isEmpty()) {
            propertyRepository.saveAndFlush(property);
            city = CityResourceIT.createEntity();
        } else {
            city = TestUtil.findAll(em, City.class).get(0);
        }
        em.persist(city);
        em.flush();
        property.setCity(city);
        propertyRepository.saveAndFlush(property);
        Long cityId = city.getId();
        // Get all the propertyList where city equals to cityId
        defaultPropertyShouldBeFound("cityId.equals=" + cityId);

        // Get all the propertyList where city equals to (cityId + 1)
        defaultPropertyShouldNotBeFound("cityId.equals=" + (cityId + 1));
    }

    @Test
    @Transactional
    void getAllPropertiesByDistrictIsEqualToSomething() throws Exception {
        District district;
        if (TestUtil.findAll(em, District.class).isEmpty()) {
            propertyRepository.saveAndFlush(property);
            district = DistrictResourceIT.createEntity(em);
        } else {
            district = TestUtil.findAll(em, District.class).get(0);
        }
        em.persist(district);
        em.flush();
        property.setDistrict(district);
        propertyRepository.saveAndFlush(property);
        Long districtId = district.getId();
        // Get all the propertyList where district equals to districtId
        defaultPropertyShouldBeFound("districtId.equals=" + districtId);

        // Get all the propertyList where district equals to (districtId + 1)
        defaultPropertyShouldNotBeFound("districtId.equals=" + (districtId + 1));
    }

    @Test
    @Transactional
    void getAllPropertiesByCreatedByIsEqualToSomething() throws Exception {
        User createdBy;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            propertyRepository.saveAndFlush(property);
            createdBy = UserResourceIT.createEntity();
        } else {
            createdBy = TestUtil.findAll(em, User.class).get(0);
        }
        em.persist(createdBy);
        em.flush();
        property.setCreatedBy(createdBy);
        propertyRepository.saveAndFlush(property);
        Long createdById = createdBy.getId();
        // Get all the propertyList where createdBy equals to createdById
        defaultPropertyShouldBeFound("createdById.equals=" + createdById);

        // Get all the propertyList where createdBy equals to (createdById + 1)
        defaultPropertyShouldNotBeFound("createdById.equals=" + (createdById + 1));
    }

    @Test
    @Transactional
    void getAllPropertiesByAmenityIsEqualToSomething() throws Exception {
        Amenity amenity;
        if (TestUtil.findAll(em, Amenity.class).isEmpty()) {
            propertyRepository.saveAndFlush(property);
            amenity = AmenityResourceIT.createEntity();
        } else {
            amenity = TestUtil.findAll(em, Amenity.class).get(0);
        }
        em.persist(amenity);
        em.flush();
        property.addAmenity(amenity);
        propertyRepository.saveAndFlush(property);
        Long amenityId = amenity.getId();
        // Get all the propertyList where amenity equals to amenityId
        defaultPropertyShouldBeFound("amenityId.equals=" + amenityId);

        // Get all the propertyList where amenity equals to (amenityId + 1)
        defaultPropertyShouldNotBeFound("amenityId.equals=" + (amenityId + 1));
    }

    private void defaultPropertyFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultPropertyShouldBeFound(shouldBeFound);
        defaultPropertyShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultPropertyShouldBeFound(String filter) throws Exception {
        restPropertyMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(property.getId().intValue())))
            .andExpect(jsonPath("$.[*].reference").value(hasItem(DEFAULT_REFERENCE)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].offerType").value(hasItem(DEFAULT_OFFER_TYPE.toString())))
            .andExpect(jsonPath("$.[*].propertyType").value(hasItem(DEFAULT_PROPERTY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].price").value(hasItem(sameNumber(DEFAULT_PRICE))))
            .andExpect(jsonPath("$.[*].area").value(hasItem(DEFAULT_AREA)))
            .andExpect(jsonPath("$.[*].bedroomCount").value(hasItem(DEFAULT_BEDROOM_COUNT)))
            .andExpect(jsonPath("$.[*].address").value(hasItem(DEFAULT_ADDRESS)))
            .andExpect(jsonPath("$.[*].latitude").value(hasItem(DEFAULT_LATITUDE)))
            .andExpect(jsonPath("$.[*].longitude").value(hasItem(DEFAULT_LONGITUDE)))
            .andExpect(jsonPath("$.[*].publicationStatus").value(hasItem(DEFAULT_PUBLICATION_STATUS.toString())))
            .andExpect(jsonPath("$.[*].availabilityStatus").value(hasItem(DEFAULT_AVAILABILITY_STATUS.toString())))
            .andExpect(jsonPath("$.[*].featured").value(hasItem(DEFAULT_FEATURED)))
            .andExpect(jsonPath("$.[*].viewCount").value(hasItem(DEFAULT_VIEW_COUNT)))
            .andExpect(jsonPath("$.[*].createdAt").value(hasItem(DEFAULT_CREATED_AT.toString())))
            .andExpect(jsonPath("$.[*].publishedAt").value(hasItem(DEFAULT_PUBLISHED_AT.toString())))
            .andExpect(jsonPath("$.[*].updatedAt").value(hasItem(DEFAULT_UPDATED_AT.toString())));

        // Check, that the count call also returns 1
        restPropertyMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultPropertyShouldNotBeFound(String filter) throws Exception {
        restPropertyMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restPropertyMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProperty() throws Exception {
        // Get the property
        restPropertyMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProperty() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the property
        Property updatedProperty = propertyRepository.findById(property.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedProperty are not directly saved in db
        em.detach(updatedProperty);
        updatedProperty
            .reference(UPDATED_REFERENCE)
            .title(UPDATED_TITLE)
            .description(UPDATED_DESCRIPTION)
            .offerType(UPDATED_OFFER_TYPE)
            .propertyType(UPDATED_PROPERTY_TYPE)
            .price(UPDATED_PRICE)
            .area(UPDATED_AREA)
            .bedroomCount(UPDATED_BEDROOM_COUNT)
            .address(UPDATED_ADDRESS)
            .latitude(UPDATED_LATITUDE)
            .longitude(UPDATED_LONGITUDE)
            .publicationStatus(UPDATED_PUBLICATION_STATUS)
            .availabilityStatus(UPDATED_AVAILABILITY_STATUS)
            .featured(UPDATED_FEATURED)
            .viewCount(UPDATED_VIEW_COUNT)
            .createdAt(UPDATED_CREATED_AT)
            .publishedAt(UPDATED_PUBLISHED_AT)
            .updatedAt(UPDATED_UPDATED_AT);
        PropertyDTO propertyDTO = propertyMapper.toDto(updatedProperty);

        restPropertyMockMvc
            .perform(
                put(ENTITY_API_URL_ID, propertyDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(propertyDTO))
            )
            .andExpect(status().isOk());

        // Validate the Property in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedPropertyToMatchAllProperties(updatedProperty);
    }

    @Test
    @Transactional
    void putNonExistingProperty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        property.setId(longCount.incrementAndGet());

        // Create the Property
        PropertyDTO propertyDTO = propertyMapper.toDto(property);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPropertyMockMvc
            .perform(
                put(ENTITY_API_URL_ID, propertyDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(propertyDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Property in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProperty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        property.setId(longCount.incrementAndGet());

        // Create the Property
        PropertyDTO propertyDTO = propertyMapper.toDto(property);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPropertyMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(propertyDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Property in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProperty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        property.setId(longCount.incrementAndGet());

        // Create the Property
        PropertyDTO propertyDTO = propertyMapper.toDto(property);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPropertyMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(propertyDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Property in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdatePropertyWithPatch() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the property using partial update
        Property partialUpdatedProperty = new Property();
        partialUpdatedProperty.setId(property.getId());

        partialUpdatedProperty
            .title(UPDATED_TITLE)
            .description(UPDATED_DESCRIPTION)
            .propertyType(UPDATED_PROPERTY_TYPE)
            .price(UPDATED_PRICE)
            .bedroomCount(UPDATED_BEDROOM_COUNT)
            .longitude(UPDATED_LONGITUDE)
            .availabilityStatus(UPDATED_AVAILABILITY_STATUS)
            .createdAt(UPDATED_CREATED_AT);

        restPropertyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProperty.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProperty))
            )
            .andExpect(status().isOk());

        // Validate the Property in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPropertyUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedProperty, property), getPersistedProperty(property));
    }

    @Test
    @Transactional
    void fullUpdatePropertyWithPatch() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the property using partial update
        Property partialUpdatedProperty = new Property();
        partialUpdatedProperty.setId(property.getId());

        partialUpdatedProperty
            .reference(UPDATED_REFERENCE)
            .title(UPDATED_TITLE)
            .description(UPDATED_DESCRIPTION)
            .offerType(UPDATED_OFFER_TYPE)
            .propertyType(UPDATED_PROPERTY_TYPE)
            .price(UPDATED_PRICE)
            .area(UPDATED_AREA)
            .bedroomCount(UPDATED_BEDROOM_COUNT)
            .address(UPDATED_ADDRESS)
            .latitude(UPDATED_LATITUDE)
            .longitude(UPDATED_LONGITUDE)
            .publicationStatus(UPDATED_PUBLICATION_STATUS)
            .availabilityStatus(UPDATED_AVAILABILITY_STATUS)
            .featured(UPDATED_FEATURED)
            .viewCount(UPDATED_VIEW_COUNT)
            .createdAt(UPDATED_CREATED_AT)
            .publishedAt(UPDATED_PUBLISHED_AT)
            .updatedAt(UPDATED_UPDATED_AT);

        restPropertyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProperty.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProperty))
            )
            .andExpect(status().isOk());

        // Validate the Property in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPropertyUpdatableFieldsEquals(partialUpdatedProperty, getPersistedProperty(partialUpdatedProperty));
    }

    @Test
    @Transactional
    void patchNonExistingProperty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        property.setId(longCount.incrementAndGet());

        // Create the Property
        PropertyDTO propertyDTO = propertyMapper.toDto(property);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPropertyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, propertyDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(propertyDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Property in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProperty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        property.setId(longCount.incrementAndGet());

        // Create the Property
        PropertyDTO propertyDTO = propertyMapper.toDto(property);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPropertyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(propertyDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Property in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProperty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        property.setId(longCount.incrementAndGet());

        // Create the Property
        PropertyDTO propertyDTO = propertyMapper.toDto(property);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPropertyMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(propertyDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Property in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProperty() throws Exception {
        // Initialize the database
        insertedProperty = propertyRepository.saveAndFlush(property);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the property
        restPropertyMockMvc
            .perform(delete(ENTITY_API_URL_ID, property.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return propertyRepository.count();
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

    protected Property getPersistedProperty(Property property) {
        return propertyRepository.findById(property.getId()).orElseThrow();
    }

    protected void assertPersistedPropertyToMatchAllProperties(Property expectedProperty) {
        assertPropertyAllPropertiesEquals(expectedProperty, getPersistedProperty(expectedProperty));
    }

    protected void assertPersistedPropertyToMatchUpdatableProperties(Property expectedProperty) {
        assertPropertyAllUpdatablePropertiesEquals(expectedProperty, getPersistedProperty(expectedProperty));
    }
}
