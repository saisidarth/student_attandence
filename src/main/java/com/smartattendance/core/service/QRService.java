package com.smartattendance.core.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.smartattendance.core.entity.ClassModule;
import com.smartattendance.core.entity.QRSession;
import com.smartattendance.core.repository.QRSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.UUID;

@Service
public class QRService {

    @Autowired
    private QRSessionRepository qrSessionRepository;

    public QRSession createSession(ClassModule classModule, int durationMinutes) {
        QRSession session = new QRSession();
        session.setClassModule(classModule);
        session.setQrCodeData(UUID.randomUUID().toString());
        session.setCreatedAt(LocalDateTime.now());
        session.setExpiresAt(LocalDateTime.now().plusMinutes(durationMinutes));
        session.setActive(true);
        return qrSessionRepository.save(session);
    }

    public String generateQRCodeBase64(String data) throws Exception {
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(data, BarcodeFormat.QR_CODE, 350, 350);

        ByteArrayOutputStream pngOutputStream = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", pngOutputStream);
        byte[] pngData = pngOutputStream.toByteArray();
        return Base64.getEncoder().encodeToString(pngData);
    }

    public boolean isValidSession(String qrCodeData) {
        return qrSessionRepository.findByQrCodeData(qrCodeData)
                .map(session -> session.isActive() && session.getExpiresAt().isAfter(LocalDateTime.now()))
                .orElse(false);
    }
}
