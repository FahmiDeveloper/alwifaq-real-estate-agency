package com.alwifaq.agency.service;

import com.alwifaq.agency.domain.Property;
import com.alwifaq.agency.repository.PropertyRepository;
import com.alwifaq.agency.service.dto.PropertyDTO;
import com.alwifaq.agency.service.mapper.PropertyMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.alwifaq.agency.domain.Property}.
 */
@Service
@Transactional
public class PropertyService {

    private static final Logger LOG = LoggerFactory.getLogger(PropertyService.class);

    private final PropertyRepository propertyRepository;

    private final PropertyMapper propertyMapper;

    public PropertyService(PropertyRepository propertyRepository, PropertyMapper propertyMapper) {
        this.propertyRepository = propertyRepository;
        this.propertyMapper = propertyMapper;
    }

    /**
     * Save a property.
     *
     * @param propertyDTO the entity to save.
     * @return the persisted entity.
     */
    public PropertyDTO save(PropertyDTO propertyDTO) {
        LOG.debug("Request to save Property : {}", propertyDTO);
        Property property = propertyMapper.toEntity(propertyDTO);
        property = propertyRepository.save(property);
        return propertyMapper.toDto(property);
    }

    /**
     * Update a property.
     *
     * @param propertyDTO the entity to save.
     * @return the persisted entity.
     */
    public PropertyDTO update(PropertyDTO propertyDTO) {
        LOG.debug("Request to update Property : {}", propertyDTO);
        Property property = propertyMapper.toEntity(propertyDTO);
        property = propertyRepository.save(property);
        return propertyMapper.toDto(property);
    }

    /**
     * Partially update a property.
     *
     * @param propertyDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<PropertyDTO> partialUpdate(PropertyDTO propertyDTO) {
        LOG.debug("Request to partially update Property : {}", propertyDTO);

        return propertyRepository
            .findById(propertyDTO.getId())
            .map(existingProperty -> {
                propertyMapper.partialUpdate(existingProperty, propertyDTO);

                return existingProperty;
            })
            .map(propertyRepository::save)
            .map(propertyMapper::toDto);
    }

    /**
     * Get all the properties with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<PropertyDTO> findAllWithEagerRelationships(Pageable pageable) {
        return propertyRepository.findAllWithEagerRelationships(pageable).map(propertyMapper::toDto);
    }

    /**
     * Get one property by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<PropertyDTO> findOne(Long id) {
        LOG.debug("Request to get Property : {}", id);
        return propertyRepository.findOneWithEagerRelationships(id).map(propertyMapper::toDto);
    }

    /**
     * Delete the property by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Property : {}", id);
        propertyRepository.deleteById(id);
    }
}
