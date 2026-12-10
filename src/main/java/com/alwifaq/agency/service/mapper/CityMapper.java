package com.alwifaq.agency.service.mapper;

import com.alwifaq.agency.domain.City;
import com.alwifaq.agency.service.dto.CityDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link City} and its DTO {@link CityDTO}.
 */
@Mapper(componentModel = "spring")
public interface CityMapper extends EntityMapper<CityDTO, City> {}
