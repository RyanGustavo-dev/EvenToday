package com.dev.evenToday.catalog.application.service.mapper;

import com.dev.evenToday.catalog.api.dto.EventoUpdate;
import com.dev.evenToday.catalog.domain.model.Eventos;
import com.dev.evenToday.catalog.domain.model.Local;
import org.mapstruct.*;

import java.util.UUID;

@Mapper(componentModel = "spring")
public interface EventoMapper {
    @BeanMapping(
            nullValuePropertyMappingStrategy =
                    NullValuePropertyMappingStrategy.IGNORE
    )
    @Mapping(target = "nome", source = "nome")
    @Mapping(target = "data_evento", source = "data_evento")
    @Mapping(target = "local", source = "localId")
    @Mapping(target = "statusEvento", ignore = true)
    void updateEntity(
            EventoUpdate dto,
            @MappingTarget Eventos entity
    );

    default Local map(UUID localId){
        if(localId == null){
            return null;
        }
        Local local = new Local();
        local.setId(localId);
        return local;
    }
}
