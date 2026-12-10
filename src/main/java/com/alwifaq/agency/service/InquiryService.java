package com.alwifaq.agency.service;

import com.alwifaq.agency.domain.Inquiry;
import com.alwifaq.agency.repository.InquiryRepository;
import com.alwifaq.agency.service.dto.InquiryDTO;
import com.alwifaq.agency.service.mapper.InquiryMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.alwifaq.agency.domain.Inquiry}.
 */
@Service
@Transactional
public class InquiryService {

    private static final Logger LOG = LoggerFactory.getLogger(InquiryService.class);

    private final InquiryRepository inquiryRepository;

    private final InquiryMapper inquiryMapper;

    public InquiryService(InquiryRepository inquiryRepository, InquiryMapper inquiryMapper) {
        this.inquiryRepository = inquiryRepository;
        this.inquiryMapper = inquiryMapper;
    }

    /**
     * Save a inquiry.
     *
     * @param inquiryDTO the entity to save.
     * @return the persisted entity.
     */
    public InquiryDTO save(InquiryDTO inquiryDTO) {
        LOG.debug("Request to save Inquiry : {}", inquiryDTO);
        Inquiry inquiry = inquiryMapper.toEntity(inquiryDTO);
        inquiry = inquiryRepository.save(inquiry);
        return inquiryMapper.toDto(inquiry);
    }

    /**
     * Update a inquiry.
     *
     * @param inquiryDTO the entity to save.
     * @return the persisted entity.
     */
    public InquiryDTO update(InquiryDTO inquiryDTO) {
        LOG.debug("Request to update Inquiry : {}", inquiryDTO);
        Inquiry inquiry = inquiryMapper.toEntity(inquiryDTO);
        inquiry = inquiryRepository.save(inquiry);
        return inquiryMapper.toDto(inquiry);
    }

    /**
     * Partially update a inquiry.
     *
     * @param inquiryDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<InquiryDTO> partialUpdate(InquiryDTO inquiryDTO) {
        LOG.debug("Request to partially update Inquiry : {}", inquiryDTO);

        return inquiryRepository
            .findById(inquiryDTO.getId())
            .map(existingInquiry -> {
                inquiryMapper.partialUpdate(existingInquiry, inquiryDTO);

                return existingInquiry;
            })
            .map(inquiryRepository::save)
            .map(inquiryMapper::toDto);
    }

    /**
     * Get all the inquiries with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<InquiryDTO> findAllWithEagerRelationships(Pageable pageable) {
        return inquiryRepository.findAllWithEagerRelationships(pageable).map(inquiryMapper::toDto);
    }

    /**
     * Get one inquiry by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<InquiryDTO> findOne(Long id) {
        LOG.debug("Request to get Inquiry : {}", id);
        return inquiryRepository.findOneWithEagerRelationships(id).map(inquiryMapper::toDto);
    }

    /**
     * Delete the inquiry by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Inquiry : {}", id);
        inquiryRepository.deleteById(id);
    }
}
