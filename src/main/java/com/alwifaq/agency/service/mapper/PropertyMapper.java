package com.alwifaq.agency.service.mapper;

import com.alwifaq.agency.domain.Amenity;
import com.alwifaq.agency.domain.City;
import com.alwifaq.agency.domain.District;
import com.alwifaq.agency.domain.Property;
import com.alwifaq.agency.domain.User;
import com.alwifaq.agency.service.dto.AmenityDTO;
import com.alwifaq.agency.service.dto.CityDTO;
import com.alwifaq.agency.service.dto.DistrictDTO;
import com.alwifaq.agency.service.dto.PropertyDTO;
import com.alwifaq.agency.service.dto.UserDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Property} and its DTO {@link PropertyDTO}.
 */
@Mapper(componentModel = "spring")
public interface PropertyMapper extends EntityMapper<PropertyDTO, Property> {
    @Mapping(target = "city", source = "city", qualifiedByName = "cityName")
    @Mapping(target = "district", source = "district", qualifiedByName = "districtName")
    @Mapping(target = "createdBy", source = "createdBy", qualifiedByName = "userLogin")
    @Mapping(target = "amenities", source = "amenities", qualifiedByName = "amenityLabelSet")
    PropertyDTO toDto(Property s);

    @Mapping(target = "removeAmenity", ignore = true)
    Property toEntity(PropertyDTO propertyDTO);

    @Named("cityName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    CityDTO toDtoCityName(City city);

    @Named("districtName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    DistrictDTO toDtoDistrictName(District district);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);

    @Named("amenityLabel")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "label", source = "label")
    AmenityDTO toDtoAmenityLabel(Amenity amenity);

    @Named("amenityLabelSet")
    default Set<AmenityDTO> toDtoAmenityLabelSet(Set<Amenity> amenity) {
        return amenity.stream().map(this::toDtoAmenityLabel).collect(Collectors.toSet());
    }
}
