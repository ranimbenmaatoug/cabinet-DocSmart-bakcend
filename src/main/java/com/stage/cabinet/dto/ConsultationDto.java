package com.stage.cabinet.dto;

import java.time.LocalDate;
import java.util.List;

public class ConsultationDto {

    private Long id;
    private LocalDate date;
    private String diagnostic;
    private String prescription;
    private String observations;

    private List<DocumentMedicalDto> documents;

    public ConsultationDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getDiagnostic() {
        return diagnostic;
    }

    public void setDiagnostic(String diagnostic) {
        this.diagnostic = diagnostic;
    }

    public String getPrescription() {
        return prescription;
    }

    public void setPrescription(String prescription) {
        this.prescription = prescription;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    public List<DocumentMedicalDto> getDocuments() {
        return documents;
    }

    public void setDocuments(List<DocumentMedicalDto> documents) {
        this.documents = documents;
    }
}