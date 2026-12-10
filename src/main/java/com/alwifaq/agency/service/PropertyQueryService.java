package com.alwifaq.agency.service;

import com.alwifaq.agency.domain.*; // for static metamodels
import com.alwifaq.agency.domain.Property;
import com.alwifaq.agency.repository.PropertyRepository;
import com.alwifaq.agency.service.criteria.PropertyCriteria;
import com.alwifaq.agency.service.dto.PropertyDTO;
import com.alwifaq.agency.service.mapper.PropertyMapper;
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
 * Service for executing complex queries for {@link Property} entities in the database.
 * The main input is a {@link PropertyCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link PropertyDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class PropertyQueryService extends QueryService<Property> {

    private static final Logger LOG = LoggerFactory.getLogger(PropertyQueryService.class);

    private final PropertyRepository propertyRepository;

    private final PropertyMapper propertyMapper;

    public PropertyQueryService(PropertyRepository propertyRepository, PropertyMapper propertyMapper) {
        this.propertyRepository = propertyRepository;
        this.propertyMapper = propertyMapper;
    }

    /**
     * Return a {@link Page} of {@link PropertyDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<PropertyDTO> findByCriteria(PropertyCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Property> specification = createSpecification(criteria);
        return propertyRepository.fetchBagRelationships(propertyRepository.findAll(specification, page)).map(propertyMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(PropertyCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Property> specification = createSpecification(criteria);
        return propertyRepository.count(specification);
    }

    /**
     * Function to convert {@link PropertyCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Property> createSpecification(PropertyCriteria criteria) {
        Specification<Property> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), Property_.id),
                buildStringSpecification(criteria.getReference(), Property_.reference),
                buildStringSpecification(criteria.getTitle(), Property_.title),
                buildSpecification(criteria.getOfferType(), Property_.offerType),
                buildSpecification(criteria.getPropertyType(), Property_.propertyType),
                buildRangeSpecification(criteria.getPrice(), Property_.price),
                buildRangeSpecification(criteria.getArea(), Property_.area),
                buildRangeSpecification(criteria.getBedroomCount(), Property_.bedroomCount),
                buildStringSpecification(criteria.getAddress(), Property_.address),
                buildRangeSpecification(criteria.getLatitude(), Property_.latitude),
                buildRangeSpecification(criteria.getLongitude(), Property_.longitude),
                buildSpecification(criteria.getPublicationStatus(), Property_.publicationStatus),
                buildSpecification(criteria.getAvailabilityStatus(), Property_.availabilityStatus),
                buildSpecification(criteria.getFeatured(), Property_.featured),
                buildRangeSpecification(criteria.getViewCount(), Property_.viewCount),
                buildRangeSpecification(criteria.getCreatedAt(), Property_.createdAt),
                buildRangeSpecification(criteria.getPublishedAt(), Property_.publishedAt),
                buildRangeSpecification(criteria.getUpdatedAt(), Property_.updatedAt),
                buildSpecification(criteria.getCityId(), root -> root.join(Property_.city, JoinType.LEFT).get(City_.id)),
                buildSpecification(criteria.getDistrictId(), root -> root.join(Property_.district, JoinType.LEFT).get(District_.id)),
                buildSpecification(criteria.getCreatedById(), root -> root.join(Property_.createdBy, JoinType.LEFT).get(User_.id)),
                buildSpecification(criteria.getAmenityId(), root -> root.join(Property_.amenities, JoinType.LEFT).get(Amenity_.id))
            );
        }
        return specification;
    }
}
