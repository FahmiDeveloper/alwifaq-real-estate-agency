package com.alwifaq.agency.service;

import com.alwifaq.agency.domain.AgencyInfo;
import com.alwifaq.agency.repository.AgencyInfoRepository;
import com.alwifaq.agency.service.dto.AgencyInfoDTO;
import com.alwifaq.agency.service.mapper.AgencyInfoMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.alwifaq.agency.domain.AgencyInfo}.
 */
@Service
@Transactional
public class AgencyInfoService {

    private static final Logger LOG = LoggerFactory.getLogger(AgencyInfoService.class);

    private final AgencyInfoRepository agencyInfoRepository;

    private final AgencyInfoMapper agencyInfoMapper;

    public AgencyInfoService(AgencyInfoRepository agencyInfoRepository, AgencyInfoMapper agencyInfoMapper) {
        this.agencyInfoRepository = agencyInfoRepository;
        this.agencyInfoMapper = agencyInfoMapper;
    }

    /**
     * Save a agencyInfo.
     *
     * @param agencyInfoDTO the entity to save.
     * @return the persisted entity.
     */
    public AgencyInfoDTO save(AgencyInfoDTO agencyInfoDTO) {
        LOG.debug("Request to save AgencyInfo : {}", agencyInfoDTO);
        AgencyInfo agencyInfo = agencyInfoMapper.toEntity(agencyInfoDTO);
        agencyInfo = agencyInfoRepository.save(agencyInfo);
        return agencyInfoMapper.toDto(agencyInfo);
    }

    /**
     * Update a agencyInfo.
     *
     * @param agencyInfoDTO the entity to save.
     * @return the persisted entity.
     */
    public AgencyInfoDTO update(AgencyInfoDTO agencyInfoDTO) {
        LOG.debug("Request to update AgencyInfo : {}", agencyInfoDTO);
        AgencyInfo agencyInfo = agencyInfoMapper.toEntity(agencyInfoDTO);
        agencyInfo = agencyInfoRepository.save(agencyInfo);
        return agencyInfoMapper.toDto(agencyInfo);
    }

    /**
     * Partially update a agencyInfo.
     *
     * @param agencyInfoDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<AgencyInfoDTO> partialUpdate(AgencyInfoDTO agencyInfoDTO) {
        LOG.debug("Request to partially update AgencyInfo : {}", agencyInfoDTO);

        return agencyInfoRepository
            .findById(agencyInfoDTO.getId())
            .map(existingAgencyInfo -> {
                agencyInfoMapper.partialUpdate(existingAgencyInfo, agencyInfoDTO);

                return existingAgencyInfo;
            })
            .map(agencyInfoRepository::save)
            .map(agencyInfoMapper::toDto);
    }

    /**
     * Get all the agencyInfos.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AgencyInfoDTO> findAll() {
        LOG.debug("Request to get all AgencyInfos");
        return agencyInfoRepository.findAll().stream().map(agencyInfoMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one agencyInfo by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<AgencyInfoDTO> findOne(Long id) {
        LOG.debug("Request to get AgencyInfo : {}", id);
        return agencyInfoRepository.findById(id).map(agencyInfoMapper::toDto);
    }

    /**
     * Delete the agencyInfo by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete AgencyInfo : {}", id);
        agencyInfoRepository.deleteById(id);
    }
}
