package com.example.eventticketplatform.QrCode.Repositories;

import com.example.eventticketplatform.ticket.domain.Entities.QrCode;
import com.example.eventticketplatform.ticket.domain.Entities.QrCodeStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface QrCodeRepository extends JpaRepository<QrCode, UUID> {

    Optional<QrCode> findByTicketIdAndStatus(UUID ticketId, QrCodeStatus status);

}
