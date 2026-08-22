package com.stage.cabinet.entity;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class RendezVous {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long idRendezVous;

private LocalDate date;
private LocalTime heureDebut;
private LocalTime heureFin;
private String motif;
private String statut;
private boolean rappelEnvoye = false;


 @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;


    public RendezVous() {
    }


    public Long getId() {
        return idRendezVous;
    }

    public void setId(Long id) {
        this.idRendezVous = id;
    }


    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }


    public LocalTime getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(LocalTime heureDebut) {
        this.heureDebut = heureDebut;
    }


    public LocalTime getHeureFin() {
        return heureFin;
    }

    public void setHeureFin(LocalTime heureFin) {
        this.heureFin = heureFin;
    }


    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }


    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }


    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }
    
    public boolean isRappelEnvoye(){
        return rappelEnvoye;
    }
    public void setRappelEnvoye(boolean rappel){
        this.rappelEnvoye=rappel;
    }
}
