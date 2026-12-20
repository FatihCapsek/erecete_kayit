package com.example.erecete_kayit.controller;

import com.example.erecete_kayit.entity.Prescription;
import com.example.erecete_kayit.service.PrescriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    public PrescriptionController(PrescriptionService prescriptionService) {
        this.prescriptionService = prescriptionService;
    }

    @PostMapping
    public ResponseEntity<Prescription> createPrescription(@RequestBody Prescription prescription) {
        return ResponseEntity.ok(prescriptionService.savePrescription(prescription));
    }

    @GetMapping
    public ResponseEntity<List<Prescription>> listPrescriptions() {
        return ResponseEntity.ok(prescriptionService.getAllPrescriptions());
    }

    @GetMapping("/{prescriptionNumber}")
    public ResponseEntity<Prescription> getPrescription(@PathVariable String prescriptionNumber) {
        return ResponseEntity.ok(prescriptionService.getByPrescriptionNumber(prescriptionNumber));
    }

    @GetMapping("/{prescriptionNumber}/verify")
    public ResponseEntity<Map<String, Object>> verifyPrescription(@PathVariable String prescriptionNumber) {
        boolean isValid = prescriptionService.verifyPrescription(prescriptionNumber);
        return ResponseEntity.ok(Map.of(
                "prescriptionNumber", prescriptionNumber,
                "valid", isValid
        ));
    }
}
