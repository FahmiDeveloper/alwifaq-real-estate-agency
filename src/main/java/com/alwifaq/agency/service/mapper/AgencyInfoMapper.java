package com.alwifaq.agency.service.mapper;

import com.alwifaq.agency.domain.AgencyInfo;
import com.alwifaq.agency.service.dto.AgencyInfoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AgencyInfo} and its DTO {@link AgencyInfoDTO}.
 */
@Mapper(componentModel = "spring")
public interface AgencyInfoMapper extends EntityMapper<AgencyInfoDTO, AgencyInfo> {}
