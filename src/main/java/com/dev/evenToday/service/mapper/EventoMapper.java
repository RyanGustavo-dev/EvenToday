package com.dev.evenToday.service.mapper;

import com.dev.evenToday.model.EventoModel;
import com.dev.evenToday.service.dto.EventoUpdate;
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
            @MappingTarget EventoModel entity
    );
}
