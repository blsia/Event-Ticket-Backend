package com.example.eventticketplatform.QrCode.Service;

import com.example.eventticketplatform.ticket.domain.Entities.QrCode;
import com.example.eventticketplatform.ticket.domain.Entities.Ticket;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public interface QrCodeService {

    QrCode generateQrCode(Ticket ticket);

    Optional<byte[]> getQrCodeImageByTicketId(UUID ticketId);

}
