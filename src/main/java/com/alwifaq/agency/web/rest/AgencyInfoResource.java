package com.alwifaq.agency.web.rest;

import com.alwifaq.agency.repository.AgencyInfoRepository;
import com.alwifaq.agency.service.AgencyInfoService;
import com.alwifaq.agency.service.dto.AgencyInfoDTO;
import com.alwifaq.agency.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.alwifaq.agency.domain.AgencyInfo}.
 */
@RestController
@RequestMapping("/api/agency-infos")
public class AgencyInfoResource {

    private static final Logger LOG = LoggerFactory.getLogger(AgencyInfoResource.class);

    private static final String ENTITY_NAME = "agencyInfo";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AgencyInfoService agencyInfoService;

    private final AgencyInfoRepository agencyInfoRepository;

    public AgencyInfoResource(AgencyInfoService agencyInfoService, AgencyInfoRepository agencyInfoRepository) {
        this.agencyInfoService = agencyInfoService;
        this.agencyInfoRepository = agencyInfoRepository;
    }

    /**
     * {@code POST  /agency-infos} : Create a new agencyInfo.
     *
     * @param agencyInfoDTO the agencyInfoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new agencyInfoDTO, or with status {@code 400 (Bad Request)} if the agencyInfo has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AgencyInfoDTO> createAgencyInfo(@Valid @RequestBody AgencyInfoDTO agencyInfoDTO) throws URISyntaxException {
        LOG.debug("REST request to save AgencyInfo : {}", agencyInfoDTO);
        if (agencyInfoDTO.getId() != null) {
            throw new BadRequestAlertException("A new agencyInfo cannot already have an ID", ENTITY_NAME, "idexists");
        }
        agencyInfoDTO = agencyInfoService.save(agencyInfoDTO);
        return ResponseEntity.created(new URI("/api/agency-infos/" + agencyInfoDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, agencyInfoDTO.getId().toString()))
            .body(agencyInfoDTO);
    }

    /**
     * {@code PUT  /agency-infos/:id} : Updates an existing agencyInfo.
     *
     * @param id the id of the agencyInfoDTO to save.
     * @param agencyInfoDTO the agencyInfoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated agencyInfoDTO,
     * or with status {@code 400 (Bad Request)} if the agencyInfoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the agencyInfoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AgencyInfoDTO> updateAgencyInfo(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody AgencyInfoDTO agencyInfoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update AgencyInfo : {}, {}", id, agencyInfoDTO);
        if (agencyInfoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, agencyInfoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!agencyInfoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        agencyInfoDTO = agencyInfoService.update(agencyInfoDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, agencyInfoDTO.getId().toString()))
            .body(agencyInfoDTO);
    }

    /**
     * {@code PATCH  /agency-infos/:id} : Partial updates given fields of an existing agencyInfo, field will ignore if it is null
     *
     * @param id the id of the agencyInfoDTO to save.
     * @param agencyInfoDTO the agencyInfoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated agencyInfoDTO,
     * or with status {@code 400 (Bad Request)} if the agencyInfoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the agencyInfoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the agencyInfoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AgencyInfoDTO> partialUpdateAgencyInfo(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody AgencyInfoDTO agencyInfoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update AgencyInfo partially : {}, {}", id, agencyInfoDTO);
        if (agencyInfoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, agencyInfoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!agencyInfoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AgencyInfoDTO> result = agencyInfoService.partialUpdate(agencyInfoDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, agencyInfoDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /agency-infos} : get all the agencyInfos.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of agencyInfos in body.
     */
    @GetMapping("")
    public List<AgencyInfoDTO> getAllAgencyInfos() {
        LOG.debug("REST request to get all AgencyInfos");
        return agencyInfoService.findAll();
    }

    /**
     * {@code GET  /agency-infos/:id} : get the "id" agencyInfo.
     *
     * @param id the id of the agencyInfoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the agencyInfoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AgencyInfoDTO> getAgencyInfo(@PathVariable("id") Long id) {
        LOG.debug("REST request to get AgencyInfo : {}", id);
        Optional<AgencyInfoDTO> agencyInfoDTO = agencyInfoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(agencyInfoDTO);
    }

    /**
     * {@code DELETE  /agency-infos/:id} : delete the "id" agencyInfo.
     *
     * @param id the id of the agencyInfoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAgencyInfo(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete AgencyInfo : {}", id);
        agencyInfoService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
