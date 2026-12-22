package com.dev.evenToday.catalog.application.service.mapper;


import com.dev.evenToday.catalog.api.dto.VenueUpdate;
import com.dev.evenToday.catalog.domain.model.Venue;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface VenueMapper {

    @BeanMapping(
            nullValuePropertyMappingStrategy =
                    NullValuePropertyMappingStrategy.IGNORE
    )
    void updateEntity(
            VenueUpdate dto,
            @MappingTarget Venue entity
    );
}
