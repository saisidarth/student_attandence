package com.smartattendance.core.repository;

import com.smartattendance.core.entity.QRSession;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface QRSessionRepository extends JpaRepository<QRSession, Long> {
    Optional<QRSession> findByQrCodeData(String qrCodeData);
}
