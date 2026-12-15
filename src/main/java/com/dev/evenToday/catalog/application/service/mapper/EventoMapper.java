package com.dev.evenToday.catalog.application.service.mapper;

import com.dev.evenToday.catalog.api.dto.EventoUpdate;
import com.dev.evenToday.catalog.domain.model.Eventos;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface EventoMapper {
    @BeanMapping(
            nullValuePropertyMappingStrategy =
                    NullValuePropertyMappingStrategy.IGNORE
    )
    @Mapping(target = "nome", source = "nome")
    @Mapping(target = "data_evento", source = "data_evento")
    @Mapping(target = "local", ignore = true)
    void updateEntity(
            EventoUpdate dto,
            @MappingTarget Eventos entity
    );
}
