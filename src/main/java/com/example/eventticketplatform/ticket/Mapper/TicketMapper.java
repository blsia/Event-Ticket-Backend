package com.example.eventticketplatform.ticket.Mapper;

import com.example.eventticketplatform.ticket.domain.Dtos.TicketDetailsDto;
import com.example.eventticketplatform.ticket.domain.Dtos.TicketSummaryDto;
import com.example.eventticketplatform.ticket.domain.Entities.Ticket;
import com.example.eventticketplatform.ticket.domain.Entities.TicketType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TicketMapper {

    @Mapping(target = "status", source = "ticketStatus")
    @Mapping(target = "price", source = "ticketType.price")
    @Mapping(target = "description", source = "ticketType.description")
    @Mapping(target = "eventName", source = "ticketType.event.name")
    @Mapping(target = "eventVenue", source = "ticketType.event.venue")
    @Mapping(target = "eventStart", source = "ticketType.event.start")
    @Mapping(target = "eventEnd", source = "ticketType.event.end")
    TicketDetailsDto toDto(Ticket ticket);

    @Mapping(target = "status", source = "ticketStatus")
    @Mapping(target = "ticketType", source = "ticketType")
    TicketSummaryDto toSummaryDto(Ticket ticket);

    TicketSummaryDto.TicketSummaryTicketType toSummaryTicketTypeDto(TicketType ticketType);

}
