package com.example.eventticketplatform.ticket.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class UpdateTicketTypesRequest {
    private String name;
    private BigDecimal price;
    private String description;
    private Integer totalAvailable;
}
