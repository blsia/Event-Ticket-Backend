package com.example.eventticketplatform.event.Mapper;

import com.example.eventticketplatform.event.domain.Event;
import com.example.eventticketplatform.event.domain.dtos.*;
import com.example.eventticketplatform.ticket.domain.CreateEventRequest;
import com.example.eventticketplatform.ticket.domain.CreateTicketTypeRequest;
import com.example.eventticketplatform.ticket.domain.Dtos.*;
import com.example.eventticketplatform.ticket.domain.Entities.TicketType;
import com.example.eventticketplatform.ticket.domain.UpdateEventRequest;
import com.example.eventticketplatform.ticket.domain.UpdateTicketTypesRequest;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EventMapper {

    CreateTicketTypeRequest fromDto(CreateTicketTypeRequestDto dto);

    CreateEventRequest fromDto(CreateEventRequestDto dto);

    UpdateTicketTypesRequest fromDto(UpdateTicketTypesRequestDto dto);

    UpdateEventRequest fromDto(UpdateEventRequestDto dto);

    CreateEventResponseDto toDto(Event event);

    ListEventTicketTypeResponseDto toDto(TicketType ticketType);

    ListEventResponseDto toListEventResponseDto(Event event);

    GetEventTicketTypeResponseDto toGetEventTicketTypeResponseDto(TicketType ticketType);

    GetEventDetailsResponseDto toGetEventDetailsResponseDto(Event event);

    UpdateEventResponseDto toUpdateEventResponseDto(Event event);

    ListPublishedEventResponseDTo toListPublishedEventDto(Event event);

    GetPublishedEventDetailsTicketTypeResponseDto toGetPublishedEventDetailsTicketTypeResponseDto(TicketType ticketType);

    GetPublishedEventDetailsResponseDto toGetPublishedEventDetailsResponseDto(Event event);
}

