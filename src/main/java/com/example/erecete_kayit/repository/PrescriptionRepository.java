package com.example.erecete_kayit.repository;

import com.example.erecete_kayit.entity.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
    Optional<Prescription> findByPrescriptionNumber(String prescriptionNumber);
    boolean existsByPrescriptionNumber(String prescriptionNumber);
}
