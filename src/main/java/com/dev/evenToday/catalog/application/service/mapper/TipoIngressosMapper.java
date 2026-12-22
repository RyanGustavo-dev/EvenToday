package com.dev.evenToday.catalog.application.service.mapper;

import com.dev.evenToday.catalog.api.dto.TipoIngressoUpdate;
import com.dev.evenToday.catalog.domain.model.Eventos;
import com.dev.evenToday.catalog.domain.model.TicketType;
import org.mapstruct.*;

import java.util.UUID;

@Mapper(componentModel = "spring")
public interface TipoIngressosMapper {

    @BeanMapping(
            nullValuePropertyMappingStrategy =
                    NullValuePropertyMappingStrategy.IGNORE
    )
    @Mapping(target = "evento", source = "eventoId")
    void updateEntity(
            TipoIngressoUpdate dto,
            @MappingTarget TicketType entity
    );

    default Eventos map(UUID eventoId){
        if(eventoId == null){
            return null;
        }
        Eventos evento = new Eventos();
        evento.setId(eventoId);
        return evento;
    }
}
