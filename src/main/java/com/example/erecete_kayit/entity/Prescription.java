package com.example.erecete_kayit.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "prescriptions")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String prescriptionNumber;

    @Column(nullable = false)
    private String patientNationalId;

    private String patientFullName;

    @Column(nullable = false)
    private String doctorFullName;

    private String institutionName;
    private String medicationName;
    private String dosage;
    private Integer quantity;
    private LocalDate issuedDate;
    private String prescriptionType;

    public Prescription() {
    }

    public Prescription(String prescriptionNumber, String patientNationalId, String patientFullName,
                        String doctorFullName, String institutionName, String medicationName,
                        String dosage, Integer quantity, LocalDate issuedDate,
                        String prescriptionType, String status) {
        this.prescriptionNumber = prescriptionNumber;
        this.patientNationalId = patientNationalId;
        this.patientFullName = patientFullName;
        this.doctorFullName = doctorFullName;
        this.institutionName = institutionName;
        this.medicationName = medicationName;
        this.dosage = dosage;
        this.quantity = quantity;
        this.issuedDate = issuedDate;
        this.prescriptionType = prescriptionType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPrescriptionNumber() {
        return prescriptionNumber;
    }

    public void setPrescriptionNumber(String prescriptionNumber) {
        this.prescriptionNumber = prescriptionNumber;
    }

    public String getPatientNationalId() {
        return patientNationalId;
    }

    public void setPatientNationalId(String patientNationalId) {
        this.patientNationalId = patientNationalId;
    }

    public String getPatientFullName() {
        return patientFullName;
    }

    public void setPatientFullName(String patientFullName) {
        this.patientFullName = patientFullName;
    }

    public String getDoctorFullName() {
        return doctorFullName;
    }

    public void setDoctorFullName(String doctorFullName) {
        this.doctorFullName = doctorFullName;
    }

    public String getInstitutionName() {
        return institutionName;
    }

    public void setInstitutionName(String institutionName) {
        this.institutionName = institutionName;
    }

    public String getMedicationName() {
        return medicationName;
    }

    public void setMedicationName(String medicationName) {
        this.medicationName = medicationName;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public LocalDate getIssuedDate() {
        return issuedDate;
    }

    public void setIssuedDate(LocalDate issuedDate) {
        this.issuedDate = issuedDate;
    }

    public String getPrescriptionType() {
        return prescriptionType;
    }

    public void setPrescriptionType(String prescriptionType) {
        this.prescriptionType = prescriptionType;
    }

}
