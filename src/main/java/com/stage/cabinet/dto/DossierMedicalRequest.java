package com.stage.cabinet.dto;

public class DossierMedicalRequest {

    private Long patientId;

    private String antecedentsMedicaux;
    private String antecedentsChirurgicaux;
    private String antecedentsFamiliaux;
    private String allergies;
    private String traitementsEnCours;
    private String habitudesDeVie;


    public DossierMedicalRequest() {
    }


    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }


    public String getAntecedentsMedicaux() {
        return antecedentsMedicaux;
    }

    public void setAntecedentsMedicaux(String antecedentsMedicaux) {
        this.antecedentsMedicaux = antecedentsMedicaux;
    }


    public String getAntecedentsChirurgicaux() {
        return antecedentsChirurgicaux;
    }

    public void setAntecedentsChirurgicaux(String antecedentsChirurgicaux) {
        this.antecedentsChirurgicaux = antecedentsChirurgicaux;
    }


    public String getAntecedentsFamiliaux() {
        return antecedentsFamiliaux;
    }

    public void setAntecedentsFamiliaux(String antecedentsFamiliaux) {
        this.antecedentsFamiliaux = antecedentsFamiliaux;
    }


    public String getAllergies() {
        return allergies;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }


    public String getTraitementsEnCours() {
        return traitementsEnCours;
    }

    public void setTraitementsEnCours(String traitementsEnCours) {
        this.traitementsEnCours = traitementsEnCours;
    }


    public String getHabitudesDeVie() {
        return habitudesDeVie;
    }

    public void setHabitudesDeVie(String habitudesDeVie) {
        this.habitudesDeVie = habitudesDeVie;
    }
}