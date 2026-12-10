package com.alwifaq.agency.service.mapper;

import com.alwifaq.agency.domain.Client;
import com.alwifaq.agency.domain.Inquiry;
import com.alwifaq.agency.domain.Property;
import com.alwifaq.agency.domain.User;
import com.alwifaq.agency.service.dto.ClientDTO;
import com.alwifaq.agency.service.dto.InquiryDTO;
import com.alwifaq.agency.service.dto.PropertyDTO;
import com.alwifaq.agency.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Inquiry} and its DTO {@link InquiryDTO}.
 */
@Mapper(componentModel = "spring")
public interface InquiryMapper extends EntityMapper<InquiryDTO, Inquiry> {
    @Mapping(target = "client", source = "client", qualifiedByName = "clientName")
    @Mapping(target = "property", source = "property", qualifiedByName = "propertyReference")
    @Mapping(target = "enteredBy", source = "enteredBy", qualifiedByName = "userLogin")
    @Mapping(target = "processedBy", source = "processedBy", qualifiedByName = "userLogin")
    InquiryDTO toDto(Inquiry s);

    @Named("clientName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    ClientDTO toDtoClientName(Client client);

    @Named("propertyReference")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "reference", source = "reference")
    PropertyDTO toDtoPropertyReference(Property property);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);
}
