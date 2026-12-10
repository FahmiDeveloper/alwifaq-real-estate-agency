package com.alwifaq.agency.service.mapper;

import com.alwifaq.agency.domain.Media;
import com.alwifaq.agency.domain.Property;
import com.alwifaq.agency.service.dto.MediaDTO;
import com.alwifaq.agency.service.dto.PropertyDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Media} and its DTO {@link MediaDTO}.
 */
@Mapper(componentModel = "spring")
public interface MediaMapper extends EntityMapper<MediaDTO, Media> {
    @Mapping(target = "property", source = "property", qualifiedByName = "propertyReference")
    MediaDTO toDto(Media s);

    @Named("propertyReference")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "reference", source = "reference")
    PropertyDTO toDtoPropertyReference(Property property);
}
