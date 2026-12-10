package com.alwifaq.agency.service;

import com.alwifaq.agency.domain.*; // for static metamodels
import com.alwifaq.agency.domain.Inquiry;
import com.alwifaq.agency.repository.InquiryRepository;
import com.alwifaq.agency.service.criteria.InquiryCriteria;
import com.alwifaq.agency.service.dto.InquiryDTO;
import com.alwifaq.agency.service.mapper.InquiryMapper;
import jakarta.persistence.criteria.JoinType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link Inquiry} entities in the database.
 * The main input is a {@link InquiryCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link InquiryDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class InquiryQueryService extends QueryService<Inquiry> {

    private static final Logger LOG = LoggerFactory.getLogger(InquiryQueryService.class);

    private final InquiryRepository inquiryRepository;

    private final InquiryMapper inquiryMapper;

    public InquiryQueryService(InquiryRepository inquiryRepository, InquiryMapper inquiryMapper) {
        this.inquiryRepository = inquiryRepository;
        this.inquiryMapper = inquiryMapper;
    }

    /**
     * Return a {@link Page} of {@link InquiryDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<InquiryDTO> findByCriteria(InquiryCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Inquiry> specification = createSpecification(criteria);
        return inquiryRepository.findAll(specification, page).map(inquiryMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(InquiryCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Inquiry> specification = createSpecification(criteria);
        return inquiryRepository.count(specification);
    }

    /**
     * Function to convert {@link InquiryCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Inquiry> createSpecification(InquiryCriteria criteria) {
        Specification<Inquiry> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), Inquiry_.id),
                buildSpecification(criteria.getSource(), Inquiry_.source),
                buildSpecification(criteria.getStatus(), Inquiry_.status),
                buildRangeSpecification(criteria.getCreatedAt(), Inquiry_.createdAt),
                buildSpecification(criteria.getClientId(), root -> root.join(Inquiry_.client, JoinType.LEFT).get(Client_.id)),
                buildSpecification(criteria.getPropertyId(), root -> root.join(Inquiry_.property, JoinType.LEFT).get(Property_.id)),
                buildSpecification(criteria.getEnteredById(), root -> root.join(Inquiry_.enteredBy, JoinType.LEFT).get(User_.id)),
                buildSpecification(criteria.getProcessedById(), root -> root.join(Inquiry_.processedBy, JoinType.LEFT).get(User_.id))
            );
        }
        return specification;
    }
}
