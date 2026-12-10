package com.alwifaq.agency.service.mapper;

import com.alwifaq.agency.domain.Client;
import com.alwifaq.agency.service.dto.ClientDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Client} and its DTO {@link ClientDTO}.
 */
@Mapper(componentModel = "spring")
public interface ClientMapper extends EntityMapper<ClientDTO, Client> {}
