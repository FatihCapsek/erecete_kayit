package com.example.erecete_kayit.service;

import com.example.erecete_kayit.entity.Prescription;
import com.example.erecete_kayit.repository.PrescriptionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;

    public PrescriptionService(PrescriptionRepository prescriptionRepository) {
        this.prescriptionRepository = prescriptionRepository;
    }

    public Prescription savePrescription(Prescription prescription) {
        if (prescription.getPrescriptionNumber() == null || prescription.getPrescriptionNumber().isBlank()) {
            prescription.setPrescriptionNumber(generateUniquePrescriptionNumber());
        } else if (prescriptionRepository.existsByPrescriptionNumber(prescription.getPrescriptionNumber())) {
            throw new IllegalArgumentException(
                    "Bu reçete numarası zaten kayıtlı: " + prescription.getPrescriptionNumber()
            );
        }

        if (prescription.getIssuedDate() == null) {
            prescription.setIssuedDate(LocalDate.now());
        }

        return prescriptionRepository.save(prescription);
    }

    public Prescription getByPrescriptionNumber(String prescriptionNumber) {
        return prescriptionRepository.findByPrescriptionNumber(prescriptionNumber)
                .orElseThrow(() -> new RuntimeException("Reçete bulunamadı: " + prescriptionNumber));
    }

    public List<Prescription> getAllPrescriptions() {
        return prescriptionRepository.findAll();
    }

    public boolean verifyPrescription(String prescriptionNumber) {
        return prescriptionRepository.existsByPrescriptionNumber(prescriptionNumber);
    }

    private String generateUniquePrescriptionNumber() {
        String number;
        do {
            String shortId = UUID.randomUUID()
                    .toString()
                    .replace("-", "")
                    .substring(0, 6)
                    .toUpperCase();
            number = "RX-" + LocalDate.now().getYear() + "-" + shortId;
        } while (prescriptionRepository.existsByPrescriptionNumber(number));

        return number;
    }
}