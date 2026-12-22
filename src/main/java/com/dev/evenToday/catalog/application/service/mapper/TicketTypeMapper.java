package com.dev.evenToday.catalog.application.service.mapper;

import com.dev.evenToday.catalog.api.dto.TicketTypeUpdate;
import com.dev.evenToday.catalog.domain.model.Event;
import com.dev.evenToday.catalog.domain.model.TicketType;
import org.mapstruct.*;

import java.util.UUID;

@Mapper(componentModel = "spring")
public interface TicketTypeMapper {

    @BeanMapping(
            nullValuePropertyMappingStrategy =
                    NullValuePropertyMappingStrategy.IGNORE
    )
    @Mapping(target = "event", source = "eventId")
    void updateEntity(
            TicketTypeUpdate dto,
            @MappingTarget TicketType entity
    );

    default Event map(UUID eventId){
        if(eventId == null){
            return null;
        }
        Event event = new Event();
        event.setId(eventId);
        return event;
    }
}
