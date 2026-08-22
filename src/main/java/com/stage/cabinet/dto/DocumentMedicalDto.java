package com.stage.cabinet.dto;

import java.time.LocalDateTime;

public class DocumentMedicalDto {

    private Long id;
    private String nomFichier;
    private String typeFichier;
    private LocalDateTime dateAjout;

    public DocumentMedicalDto() {
    }

    public DocumentMedicalDto(
            Long id,
            String nomFichier,
            String typeFichier,
            LocalDateTime dateAjout) {

        this.id = id;
        this.nomFichier = nomFichier;
        this.typeFichier = typeFichier;
        this.dateAjout = dateAjout;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomFichier() {
        return nomFichier;
    }

    public void setNomFichier(String nomFichier) {
        this.nomFichier = nomFichier;
    }

    public String getTypeFichier() {
        return typeFichier;
    }

    public void setTypeFichier(String typeFichier) {
        this.typeFichier = typeFichier;
    }

    public LocalDateTime getDateAjout() {
        return dateAjout;
    }

    public void setDateAjout(LocalDateTime dateAjout) {
        this.dateAjout = dateAjout;
    }
}