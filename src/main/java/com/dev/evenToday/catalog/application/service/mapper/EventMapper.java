package com.dev.evenToday.catalog.application.service.mapper;

import com.dev.evenToday.catalog.api.dto.EventUpdate;
import com.dev.evenToday.catalog.domain.model.Event;
import com.dev.evenToday.catalog.domain.model.Venue;
import org.mapstruct.*;

import java.util.UUID;

@Mapper(componentModel = "spring")
public interface EventMapper {
    @BeanMapping(
            nullValuePropertyMappingStrategy =
                    NullValuePropertyMappingStrategy.IGNORE
    )
    @Mapping(target = "name", source = "name")
    @Mapping(target = "eventDate", source = "eventDate")
    @Mapping(target = "venue", source = "venueId")
    @Mapping(target = "statusEvent", ignore = true)
    void updateEntity(
            EventUpdate dto,
            @MappingTarget Event entity
    );

    default Venue map(UUID venueId){
        if(venueId == null){
            return null;
        }
        Venue venue = new Venue();
        venue.setId(venueId);
        return venue;
    }
}
