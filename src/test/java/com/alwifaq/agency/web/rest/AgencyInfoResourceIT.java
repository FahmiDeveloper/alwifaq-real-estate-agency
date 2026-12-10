package com.alwifaq.agency.web.rest;

import static com.alwifaq.agency.domain.AgencyInfoAsserts.*;
import static com.alwifaq.agency.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.alwifaq.agency.IntegrationTest;
import com.alwifaq.agency.domain.AgencyInfo;
import com.alwifaq.agency.repository.AgencyInfoRepository;
import com.alwifaq.agency.service.dto.AgencyInfoDTO;
import com.alwifaq.agency.service.mapper.AgencyInfoMapper;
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
 * Integration tests for the {@link AgencyInfoResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class AgencyInfoResourceIT {

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_LOGO_URL = "AAAAAAAAAA";
    private static final String UPDATED_LOGO_URL = "BBBBBBBBBB";

    private static final String DEFAULT_HEADER_PHOTO_URL = "AAAAAAAAAA";
    private static final String UPDATED_HEADER_PHOTO_URL = "BBBBBBBBBB";

    private static final String DEFAULT_PHONE = "AAAAAAAAAA";
    private static final String UPDATED_PHONE = "BBBBBBBBBB";

    private static final String DEFAULT_WHATSAPP_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_WHATSAPP_NUMBER = "BBBBBBBBBB";

    private static final String DEFAULT_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS = "BBBBBBBBBB";

    private static final String DEFAULT_OPENING_HOURS = "AAAAAAAAAA";
    private static final String UPDATED_OPENING_HOURS = "BBBBBBBBBB";

    private static final String DEFAULT_ABOUT_TEXT = "AAAAAAAAAA";
    private static final String UPDATED_ABOUT_TEXT = "BBBBBBBBBB";

    private static final Double DEFAULT_LATITUDE = -90D;
    private static final Double UPDATED_LATITUDE = -89D;

    private static final Double DEFAULT_LONGITUDE = -180D;
    private static final Double UPDATED_LONGITUDE = -179D;

    private static final String ENTITY_API_URL = "/api/agency-infos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AgencyInfoRepository agencyInfoRepository;

    @Autowired
    private AgencyInfoMapper agencyInfoMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAgencyInfoMockMvc;

    private AgencyInfo agencyInfo;

    private AgencyInfo insertedAgencyInfo;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AgencyInfo createEntity() {
        return new AgencyInfo()
            .name(DEFAULT_NAME)
            .logoUrl(DEFAULT_LOGO_URL)
            .headerPhotoUrl(DEFAULT_HEADER_PHOTO_URL)
            .phone(DEFAULT_PHONE)
            .whatsappNumber(DEFAULT_WHATSAPP_NUMBER)
            .address(DEFAULT_ADDRESS)
            .openingHours(DEFAULT_OPENING_HOURS)
            .aboutText(DEFAULT_ABOUT_TEXT)
            .latitude(DEFAULT_LATITUDE)
            .longitude(DEFAULT_LONGITUDE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AgencyInfo createUpdatedEntity() {
        return new AgencyInfo()
            .name(UPDATED_NAME)
            .logoUrl(UPDATED_LOGO_URL)
            .headerPhotoUrl(UPDATED_HEADER_PHOTO_URL)
            .phone(UPDATED_PHONE)
            .whatsappNumber(UPDATED_WHATSAPP_NUMBER)
            .address(UPDATED_ADDRESS)
            .openingHours(UPDATED_OPENING_HOURS)
            .aboutText(UPDATED_ABOUT_TEXT)
            .latitude(UPDATED_LATITUDE)
            .longitude(UPDATED_LONGITUDE);
    }

    @BeforeEach
    void initTest() {
        agencyInfo = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAgencyInfo != null) {
            agencyInfoRepository.delete(insertedAgencyInfo);
            insertedAgencyInfo = null;
        }
    }

    @Test
    @Transactional
    void createAgencyInfo() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AgencyInfo
        AgencyInfoDTO agencyInfoDTO = agencyInfoMapper.toDto(agencyInfo);
        var returnedAgencyInfoDTO = om.readValue(
            restAgencyInfoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(agencyInfoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AgencyInfoDTO.class
        );

        // Validate the AgencyInfo in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAgencyInfo = agencyInfoMapper.toEntity(returnedAgencyInfoDTO);
        assertAgencyInfoUpdatableFieldsEquals(returnedAgencyInfo, getPersistedAgencyInfo(returnedAgencyInfo));

        insertedAgencyInfo = returnedAgencyInfo;
    }

    @Test
    @Transactional
    void createAgencyInfoWithExistingId() throws Exception {
        // Create the AgencyInfo with an existing ID
        agencyInfo.setId(1L);
        AgencyInfoDTO agencyInfoDTO = agencyInfoMapper.toDto(agencyInfo);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAgencyInfoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(agencyInfoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the AgencyInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        agencyInfo.setName(null);

        // Create the AgencyInfo, which fails.
        AgencyInfoDTO agencyInfoDTO = agencyInfoMapper.toDto(agencyInfo);

        restAgencyInfoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(agencyInfoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllAgencyInfos() throws Exception {
        // Initialize the database
        insertedAgencyInfo = agencyInfoRepository.saveAndFlush(agencyInfo);

        // Get all the agencyInfoList
        restAgencyInfoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(agencyInfo.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].logoUrl").value(hasItem(DEFAULT_LOGO_URL)))
            .andExpect(jsonPath("$.[*].headerPhotoUrl").value(hasItem(DEFAULT_HEADER_PHOTO_URL)))
            .andExpect(jsonPath("$.[*].phone").value(hasItem(DEFAULT_PHONE)))
            .andExpect(jsonPath("$.[*].whatsappNumber").value(hasItem(DEFAULT_WHATSAPP_NUMBER)))
            .andExpect(jsonPath("$.[*].address").value(hasItem(DEFAULT_ADDRESS)))
            .andExpect(jsonPath("$.[*].openingHours").value(hasItem(DEFAULT_OPENING_HOURS)))
            .andExpect(jsonPath("$.[*].aboutText").value(hasItem(DEFAULT_ABOUT_TEXT)))
            .andExpect(jsonPath("$.[*].latitude").value(hasItem(DEFAULT_LATITUDE)))
            .andExpect(jsonPath("$.[*].longitude").value(hasItem(DEFAULT_LONGITUDE)));
    }

    @Test
    @Transactional
    void getAgencyInfo() throws Exception {
        // Initialize the database
        insertedAgencyInfo = agencyInfoRepository.saveAndFlush(agencyInfo);

        // Get the agencyInfo
        restAgencyInfoMockMvc
            .perform(get(ENTITY_API_URL_ID, agencyInfo.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(agencyInfo.getId().intValue()))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.logoUrl").value(DEFAULT_LOGO_URL))
            .andExpect(jsonPath("$.headerPhotoUrl").value(DEFAULT_HEADER_PHOTO_URL))
            .andExpect(jsonPath("$.phone").value(DEFAULT_PHONE))
            .andExpect(jsonPath("$.whatsappNumber").value(DEFAULT_WHATSAPP_NUMBER))
            .andExpect(jsonPath("$.address").value(DEFAULT_ADDRESS))
            .andExpect(jsonPath("$.openingHours").value(DEFAULT_OPENING_HOURS))
            .andExpect(jsonPath("$.aboutText").value(DEFAULT_ABOUT_TEXT))
            .andExpect(jsonPath("$.latitude").value(DEFAULT_LATITUDE))
            .andExpect(jsonPath("$.longitude").value(DEFAULT_LONGITUDE));
    }

    @Test
    @Transactional
    void getNonExistingAgencyInfo() throws Exception {
        // Get the agencyInfo
        restAgencyInfoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAgencyInfo() throws Exception {
        // Initialize the database
        insertedAgencyInfo = agencyInfoRepository.saveAndFlush(agencyInfo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the agencyInfo
        AgencyInfo updatedAgencyInfo = agencyInfoRepository.findById(agencyInfo.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAgencyInfo are not directly saved in db
        em.detach(updatedAgencyInfo);
        updatedAgencyInfo
            .name(UPDATED_NAME)
            .logoUrl(UPDATED_LOGO_URL)
            .headerPhotoUrl(UPDATED_HEADER_PHOTO_URL)
            .phone(UPDATED_PHONE)
            .whatsappNumber(UPDATED_WHATSAPP_NUMBER)
            .address(UPDATED_ADDRESS)
            .openingHours(UPDATED_OPENING_HOURS)
            .aboutText(UPDATED_ABOUT_TEXT)
            .latitude(UPDATED_LATITUDE)
            .longitude(UPDATED_LONGITUDE);
        AgencyInfoDTO agencyInfoDTO = agencyInfoMapper.toDto(updatedAgencyInfo);

        restAgencyInfoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agencyInfoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(agencyInfoDTO))
            )
            .andExpect(status().isOk());

        // Validate the AgencyInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAgencyInfoToMatchAllProperties(updatedAgencyInfo);
    }

    @Test
    @Transactional
    void putNonExistingAgencyInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        agencyInfo.setId(longCount.incrementAndGet());

        // Create the AgencyInfo
        AgencyInfoDTO agencyInfoDTO = agencyInfoMapper.toDto(agencyInfo);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgencyInfoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agencyInfoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(agencyInfoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgencyInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAgencyInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        agencyInfo.setId(longCount.incrementAndGet());

        // Create the AgencyInfo
        AgencyInfoDTO agencyInfoDTO = agencyInfoMapper.toDto(agencyInfo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgencyInfoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(agencyInfoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgencyInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAgencyInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        agencyInfo.setId(longCount.incrementAndGet());

        // Create the AgencyInfo
        AgencyInfoDTO agencyInfoDTO = agencyInfoMapper.toDto(agencyInfo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgencyInfoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(agencyInfoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AgencyInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAgencyInfoWithPatch() throws Exception {
        // Initialize the database
        insertedAgencyInfo = agencyInfoRepository.saveAndFlush(agencyInfo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the agencyInfo using partial update
        AgencyInfo partialUpdatedAgencyInfo = new AgencyInfo();
        partialUpdatedAgencyInfo.setId(agencyInfo.getId());

        partialUpdatedAgencyInfo.logoUrl(UPDATED_LOGO_URL).phone(UPDATED_PHONE).address(UPDATED_ADDRESS);

        restAgencyInfoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgencyInfo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAgencyInfo))
            )
            .andExpect(status().isOk());

        // Validate the AgencyInfo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAgencyInfoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAgencyInfo, agencyInfo),
            getPersistedAgencyInfo(agencyInfo)
        );
    }

    @Test
    @Transactional
    void fullUpdateAgencyInfoWithPatch() throws Exception {
        // Initialize the database
        insertedAgencyInfo = agencyInfoRepository.saveAndFlush(agencyInfo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the agencyInfo using partial update
        AgencyInfo partialUpdatedAgencyInfo = new AgencyInfo();
        partialUpdatedAgencyInfo.setId(agencyInfo.getId());

        partialUpdatedAgencyInfo
            .name(UPDATED_NAME)
            .logoUrl(UPDATED_LOGO_URL)
            .headerPhotoUrl(UPDATED_HEADER_PHOTO_URL)
            .phone(UPDATED_PHONE)
            .whatsappNumber(UPDATED_WHATSAPP_NUMBER)
            .address(UPDATED_ADDRESS)
            .openingHours(UPDATED_OPENING_HOURS)
            .aboutText(UPDATED_ABOUT_TEXT)
            .latitude(UPDATED_LATITUDE)
            .longitude(UPDATED_LONGITUDE);

        restAgencyInfoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgencyInfo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAgencyInfo))
            )
            .andExpect(status().isOk());

        // Validate the AgencyInfo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAgencyInfoUpdatableFieldsEquals(partialUpdatedAgencyInfo, getPersistedAgencyInfo(partialUpdatedAgencyInfo));
    }

    @Test
    @Transactional
    void patchNonExistingAgencyInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        agencyInfo.setId(longCount.incrementAndGet());

        // Create the AgencyInfo
        AgencyInfoDTO agencyInfoDTO = agencyInfoMapper.toDto(agencyInfo);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgencyInfoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, agencyInfoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(agencyInfoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgencyInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAgencyInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        agencyInfo.setId(longCount.incrementAndGet());

        // Create the AgencyInfo
        AgencyInfoDTO agencyInfoDTO = agencyInfoMapper.toDto(agencyInfo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgencyInfoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(agencyInfoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgencyInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAgencyInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        agencyInfo.setId(longCount.incrementAndGet());

        // Create the AgencyInfo
        AgencyInfoDTO agencyInfoDTO = agencyInfoMapper.toDto(agencyInfo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgencyInfoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(agencyInfoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AgencyInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAgencyInfo() throws Exception {
        // Initialize the database
        insertedAgencyInfo = agencyInfoRepository.saveAndFlush(agencyInfo);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the agencyInfo
        restAgencyInfoMockMvc
            .perform(delete(ENTITY_API_URL_ID, agencyInfo.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return agencyInfoRepository.count();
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

    protected AgencyInfo getPersistedAgencyInfo(AgencyInfo agencyInfo) {
        return agencyInfoRepository.findById(agencyInfo.getId()).orElseThrow();
    }

    protected void assertPersistedAgencyInfoToMatchAllProperties(AgencyInfo expectedAgencyInfo) {
        assertAgencyInfoAllPropertiesEquals(expectedAgencyInfo, getPersistedAgencyInfo(expectedAgencyInfo));
    }

    protected void assertPersistedAgencyInfoToMatchUpdatableProperties(AgencyInfo expectedAgencyInfo) {
        assertAgencyInfoAllUpdatablePropertiesEquals(expectedAgencyInfo, getPersistedAgencyInfo(expectedAgencyInfo));
    }
}
