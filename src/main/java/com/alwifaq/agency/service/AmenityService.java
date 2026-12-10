package com.alwifaq.agency.service;

import com.alwifaq.agency.domain.Amenity;
import com.alwifaq.agency.repository.AmenityRepository;
import com.alwifaq.agency.service.dto.AmenityDTO;
import com.alwifaq.agency.service.mapper.AmenityMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.alwifaq.agency.domain.Amenity}.
 */
@Service
@Transactional
public class AmenityService {

    private static final Logger LOG = LoggerFactory.getLogger(AmenityService.class);

    private final AmenityRepository amenityRepository;

    private final AmenityMapper amenityMapper;

    public AmenityService(AmenityRepository amenityRepository, AmenityMapper amenityMapper) {
        this.amenityRepository = amenityRepository;
        this.amenityMapper = amenityMapper;
    }

    /**
     * Save a amenity.
     *
     * @param amenityDTO the entity to save.
     * @return the persisted entity.
     */
    public AmenityDTO save(AmenityDTO amenityDTO) {
        LOG.debug("Request to save Amenity : {}", amenityDTO);
        Amenity amenity = amenityMapper.toEntity(amenityDTO);
        amenity = amenityRepository.save(amenity);
        return amenityMapper.toDto(amenity);
    }

    /**
     * Update a amenity.
     *
     * @param amenityDTO the entity to save.
     * @return the persisted entity.
     */
    public AmenityDTO update(AmenityDTO amenityDTO) {
        LOG.debug("Request to update Amenity : {}", amenityDTO);
        Amenity amenity = amenityMapper.toEntity(amenityDTO);
        amenity = amenityRepository.save(amenity);
        return amenityMapper.toDto(amenity);
    }

    /**
     * Partially update a amenity.
     *
     * @param amenityDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<AmenityDTO> partialUpdate(AmenityDTO amenityDTO) {
        LOG.debug("Request to partially update Amenity : {}", amenityDTO);

        return amenityRepository
            .findById(amenityDTO.getId())
            .map(existingAmenity -> {
                amenityMapper.partialUpdate(existingAmenity, amenityDTO);

                return existingAmenity;
            })
            .map(amenityRepository::save)
            .map(amenityMapper::toDto);
    }

    /**
     * Get all the amenities.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AmenityDTO> findAll() {
        LOG.debug("Request to get all Amenities");
        return amenityRepository.findAll().stream().map(amenityMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one amenity by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<AmenityDTO> findOne(Long id) {
        LOG.debug("Request to get Amenity : {}", id);
        return amenityRepository.findById(id).map(amenityMapper::toDto);
    }

    /**
     * Delete the amenity by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Amenity : {}", id);
        amenityRepository.deleteById(id);
    }
}
