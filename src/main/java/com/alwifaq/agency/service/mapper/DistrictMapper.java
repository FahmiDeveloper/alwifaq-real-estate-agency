package com.alwifaq.agency.service.mapper;

import com.alwifaq.agency.domain.City;
import com.alwifaq.agency.domain.District;
import com.alwifaq.agency.service.dto.CityDTO;
import com.alwifaq.agency.service.dto.DistrictDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link District} and its DTO {@link DistrictDTO}.
 */
@Mapper(componentModel = "spring")
public interface DistrictMapper extends EntityMapper<DistrictDTO, District> {
    @Mapping(target = "city", source = "city", qualifiedByName = "cityName")
    DistrictDTO toDto(District s);

    @Named("cityName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    CityDTO toDtoCityName(City city);
}
