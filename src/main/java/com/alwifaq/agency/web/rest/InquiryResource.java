package com.alwifaq.agency.web.rest;

import com.alwifaq.agency.repository.InquiryRepository;
import com.alwifaq.agency.service.InquiryQueryService;
import com.alwifaq.agency.service.InquiryService;
import com.alwifaq.agency.service.criteria.InquiryCriteria;
import com.alwifaq.agency.service.dto.InquiryDTO;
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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.alwifaq.agency.domain.Inquiry}.
 */
@RestController
@RequestMapping("/api/inquiries")
public class InquiryResource {

    private static final Logger LOG = LoggerFactory.getLogger(InquiryResource.class);

    private static final String ENTITY_NAME = "inquiry";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final InquiryService inquiryService;

    private final InquiryRepository inquiryRepository;

    private final InquiryQueryService inquiryQueryService;

    public InquiryResource(InquiryService inquiryService, InquiryRepository inquiryRepository, InquiryQueryService inquiryQueryService) {
        this.inquiryService = inquiryService;
        this.inquiryRepository = inquiryRepository;
        this.inquiryQueryService = inquiryQueryService;
    }

    /**
     * {@code POST  /inquiries} : Create a new inquiry.
     *
     * @param inquiryDTO the inquiryDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new inquiryDTO, or with status {@code 400 (Bad Request)} if the inquiry has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<InquiryDTO> createInquiry(@Valid @RequestBody InquiryDTO inquiryDTO) throws URISyntaxException {
        LOG.debug("REST request to save Inquiry : {}", inquiryDTO);
        if (inquiryDTO.getId() != null) {
            throw new BadRequestAlertException("A new inquiry cannot already have an ID", ENTITY_NAME, "idexists");
        }
        inquiryDTO = inquiryService.save(inquiryDTO);
        return ResponseEntity.created(new URI("/api/inquiries/" + inquiryDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, inquiryDTO.getId().toString()))
            .body(inquiryDTO);
    }

    /**
     * {@code PUT  /inquiries/:id} : Updates an existing inquiry.
     *
     * @param id the id of the inquiryDTO to save.
     * @param inquiryDTO the inquiryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated inquiryDTO,
     * or with status {@code 400 (Bad Request)} if the inquiryDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the inquiryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<InquiryDTO> updateInquiry(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody InquiryDTO inquiryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Inquiry : {}, {}", id, inquiryDTO);
        if (inquiryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, inquiryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!inquiryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        inquiryDTO = inquiryService.update(inquiryDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, inquiryDTO.getId().toString()))
            .body(inquiryDTO);
    }

    /**
     * {@code PATCH  /inquiries/:id} : Partial updates given fields of an existing inquiry, field will ignore if it is null
     *
     * @param id the id of the inquiryDTO to save.
     * @param inquiryDTO the inquiryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated inquiryDTO,
     * or with status {@code 400 (Bad Request)} if the inquiryDTO is not valid,
     * or with status {@code 404 (Not Found)} if the inquiryDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the inquiryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<InquiryDTO> partialUpdateInquiry(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody InquiryDTO inquiryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Inquiry partially : {}, {}", id, inquiryDTO);
        if (inquiryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, inquiryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!inquiryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<InquiryDTO> result = inquiryService.partialUpdate(inquiryDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, inquiryDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /inquiries} : get all the inquiries.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of inquiries in body.
     */
    @GetMapping("")
    public ResponseEntity<List<InquiryDTO>> getAllInquiries(
        InquiryCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get Inquiries by criteria: {}", criteria);

        Page<InquiryDTO> page = inquiryQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /inquiries/count} : count all the inquiries.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countInquiries(InquiryCriteria criteria) {
        LOG.debug("REST request to count Inquiries by criteria: {}", criteria);
        return ResponseEntity.ok().body(inquiryQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /inquiries/:id} : get the "id" inquiry.
     *
     * @param id the id of the inquiryDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the inquiryDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<InquiryDTO> getInquiry(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Inquiry : {}", id);
        Optional<InquiryDTO> inquiryDTO = inquiryService.findOne(id);
        return ResponseUtil.wrapOrNotFound(inquiryDTO);
    }

    /**
     * {@code DELETE  /inquiries/:id} : delete the "id" inquiry.
     *
     * @param id the id of the inquiryDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInquiry(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Inquiry : {}", id);
        inquiryService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
