package com.example.eventticketplatform.ticket.service;

import com.example.eventticketplatform.ticket.domain.Dtos.TicketValidationResponseDto;
import com.example.eventticketplatform.ticket.domain.Entities.TicketValidationMethod;

import java.util.UUID;

public interface TicketValidationService {

    TicketValidationResponseDto validate(UUID id, TicketValidationMethod method);

}
