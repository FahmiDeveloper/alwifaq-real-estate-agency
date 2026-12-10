package com.alwifaq.agency.web.rest;

import static com.alwifaq.agency.domain.AmenityAsserts.*;
import static com.alwifaq.agency.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.alwifaq.agency.IntegrationTest;
import com.alwifaq.agency.domain.Amenity;
import com.alwifaq.agency.repository.AmenityRepository;
import com.alwifaq.agency.service.dto.AmenityDTO;
import com.alwifaq.agency.service.mapper.AmenityMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link AmenityResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class AmenityResourceIT {

    private static final String DEFAULT_LABEL = "AAAAAAAAAA";
    private static final String UPDATED_LABEL = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/amenities";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AmenityRepository amenityRepository;

    @Autowired
    private AmenityMapper amenityMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAmenityMockMvc;

    private Amenity amenity;

    private Amenity insertedAmenity;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Amenity createEntity() {
        return new Amenity().label(DEFAULT_LABEL);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Amenity createUpdatedEntity() {
        return new Amenity().label(UPDATED_LABEL);
    }

    @BeforeEach
    void initTest() {
        amenity = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAmenity != null) {
            amenityRepository.delete(insertedAmenity);
            insertedAmenity = null;
        }
    }

    @Test
    @Transactional
    void createAmenity() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Amenity
        AmenityDTO amenityDTO = amenityMapper.toDto(amenity);
        var returnedAmenityDTO = om.readValue(
            restAmenityMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(amenityDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AmenityDTO.class
        );

        // Validate the Amenity in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAmenity = amenityMapper.toEntity(returnedAmenityDTO);
        assertAmenityUpdatableFieldsEquals(returnedAmenity, getPersistedAmenity(returnedAmenity));

        insertedAmenity = returnedAmenity;
    }

    @Test
    @Transactional
    void createAmenityWithExistingId() throws Exception {
        // Create the Amenity with an existing ID
        amenity.setId(1L);
        AmenityDTO amenityDTO = amenityMapper.toDto(amenity);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAmenityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(amenityDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Amenity in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkLabelIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        amenity.setLabel(null);

        // Create the Amenity, which fails.
        AmenityDTO amenityDTO = amenityMapper.toDto(amenity);

        restAmenityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(amenityDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllAmenities() throws Exception {
        // Initialize the database
        insertedAmenity = amenityRepository.saveAndFlush(amenity);

        // Get all the amenityList
        restAmenityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(amenity.getId().intValue())))
            .andExpect(jsonPath("$.[*].label").value(hasItem(DEFAULT_LABEL)));
    }

    @Test
    @Transactional
    void getAmenity() throws Exception {
        // Initialize the database
        insertedAmenity = amenityRepository.saveAndFlush(amenity);

        // Get the amenity
        restAmenityMockMvc
            .perform(get(ENTITY_API_URL_ID, amenity.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(amenity.getId().intValue()))
            .andExpect(jsonPath("$.label").value(DEFAULT_LABEL));
    }

    @Test
    @Transactional
    void getNonExistingAmenity() throws Exception {
        // Get the amenity
        restAmenityMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAmenity() throws Exception {
        // Initialize the database
        insertedAmenity = amenityRepository.saveAndFlush(amenity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the amenity
        Amenity updatedAmenity = amenityRepository.findById(amenity.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAmenity are not directly saved in db
        em.detach(updatedAmenity);
        updatedAmenity.label(UPDATED_LABEL);
        AmenityDTO amenityDTO = amenityMapper.toDto(updatedAmenity);

        restAmenityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, amenityDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(amenityDTO))
            )
            .andExpect(status().isOk());

        // Validate the Amenity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAmenityToMatchAllProperties(updatedAmenity);
    }

    @Test
    @Transactional
    void putNonExistingAmenity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        amenity.setId(longCount.incrementAndGet());

        // Create the Amenity
        AmenityDTO amenityDTO = amenityMapper.toDto(amenity);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAmenityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, amenityDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(amenityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Amenity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAmenity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        amenity.setId(longCount.incrementAndGet());

        // Create the Amenity
        AmenityDTO amenityDTO = amenityMapper.toDto(amenity);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAmenityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(amenityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Amenity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAmenity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        amenity.setId(longCount.incrementAndGet());

        // Create the Amenity
        AmenityDTO amenityDTO = amenityMapper.toDto(amenity);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAmenityMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(amenityDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Amenity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAmenityWithPatch() throws Exception {
        // Initialize the database
        insertedAmenity = amenityRepository.saveAndFlush(amenity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the amenity using partial update
        Amenity partialUpdatedAmenity = new Amenity();
        partialUpdatedAmenity.setId(amenity.getId());

        restAmenityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAmenity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAmenity))
            )
            .andExpect(status().isOk());

        // Validate the Amenity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAmenityUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedAmenity, amenity), getPersistedAmenity(amenity));
    }

    @Test
    @Transactional
    void fullUpdateAmenityWithPatch() throws Exception {
        // Initialize the database
        insertedAmenity = amenityRepository.saveAndFlush(amenity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the amenity using partial update
        Amenity partialUpdatedAmenity = new Amenity();
        partialUpdatedAmenity.setId(amenity.getId());

        partialUpdatedAmenity.label(UPDATED_LABEL);

        restAmenityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAmenity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAmenity))
            )
            .andExpect(status().isOk());

        // Validate the Amenity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAmenityUpdatableFieldsEquals(partialUpdatedAmenity, getPersistedAmenity(partialUpdatedAmenity));
    }

    @Test
    @Transactional
    void patchNonExistingAmenity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        amenity.setId(longCount.incrementAndGet());

        // Create the Amenity
        AmenityDTO amenityDTO = amenityMapper.toDto(amenity);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAmenityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, amenityDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(amenityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Amenity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAmenity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        amenity.setId(longCount.incrementAndGet());

        // Create the Amenity
        AmenityDTO amenityDTO = amenityMapper.toDto(amenity);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAmenityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(amenityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Amenity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAmenity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        amenity.setId(longCount.incrementAndGet());

        // Create the Amenity
        AmenityDTO amenityDTO = amenityMapper.toDto(amenity);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAmenityMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(amenityDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Amenity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAmenity() throws Exception {
        // Initialize the database
        insertedAmenity = amenityRepository.saveAndFlush(amenity);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the amenity
        restAmenityMockMvc
            .perform(delete(ENTITY_API_URL_ID, amenity.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return amenityRepository.count();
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

    protected Amenity getPersistedAmenity(Amenity amenity) {
        return amenityRepository.findById(amenity.getId()).orElseThrow();
    }

    protected void assertPersistedAmenityToMatchAllProperties(Amenity expectedAmenity) {
        assertAmenityAllPropertiesEquals(expectedAmenity, getPersistedAmenity(expectedAmenity));
    }

    protected void assertPersistedAmenityToMatchUpdatableProperties(Amenity expectedAmenity) {
        assertAmenityAllUpdatablePropertiesEquals(expectedAmenity, getPersistedAmenity(expectedAmenity));
    }
}
