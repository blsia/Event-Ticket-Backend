package com.example.eventticketplatform.ticket.domain.Dtos;

import com.example.eventticketplatform.ticket.domain.Entities.TicketStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TicketSummaryDto {

    private UUID id;

    private TicketStatus status;

    private TicketSummaryTicketType ticketType;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TicketSummaryTicketType {

        private UUID id;

        private String name;

        private BigDecimal price;

    }

}
