package com.dev.evenToday.catalog.application.service.mapper;


import com.dev.evenToday.catalog.api.dto.LocalUpdate;
import com.dev.evenToday.catalog.domain.model.Local;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface LocalMapper {

    @BeanMapping(
            nullValuePropertyMappingStrategy =
                    NullValuePropertyMappingStrategy.IGNORE
    )
    void updateEntity(
            LocalUpdate dto,
            @MappingTarget Local entity
    );
}
