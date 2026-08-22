package com.stage.cabinet.entity;

import java.time.LocalDate;

import jakarta.persistence.*;


@Entity
public class DossierMedical {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private Patient patient;
 
   private LocalDate dateCreation;
   @ManyToOne
   private Medecin medecinCreateur;

   @Column(columnDefinition = "TEXT")
    private String antecedentsMedicaux;

    @Column(columnDefinition = "TEXT")
    private String antecedentsChirurgicaux;

    @Column(columnDefinition = "TEXT")
    private String allergies;

    @Column(columnDefinition = "TEXT")
    private String traitementsEnCours;

    @Column(columnDefinition = "TEXT")
    private String habitudesDeVie;

    @Column(columnDefinition = "TEXT")
    private String antecedentsFamiliaux;

    
   public DossierMedical(){}
   
   public Long getId(){
    return this.id;
   }
   public void setId(Long idNew){
    this.id=idNew;
   }

   public Patient getPatient(){
    return this.patient;
   }
   public void setPatient(Patient patientNew){
    this.patient=patientNew;
   }
   public Medecin getMedecinCreateur(){
    return this.medecinCreateur;
   }
   public void setMedecinCreateur(Medecin medecinCreateurNew){
    this.medecinCreateur=medecinCreateurNew;
   }
   public LocalDate getDateCreation(){
    return this.dateCreation;
   }
    public void setDateCreation(LocalDate dateCreationNew){
     this.dateCreation=dateCreationNew;
    }
    public String getAntecedentsMedicaux(){
        return this.antecedentsMedicaux;
    }
    public void setAntecedentsMedicaux(String antecedentsMedicauxNew){
        this.antecedentsMedicaux=antecedentsMedicauxNew;
    }
    public String getAntecedentsChirurgicaux(){
        return this.antecedentsChirurgicaux;
    }
    public void setAntecedentsChirurgicaux(String antecedentsChirurgicauxNew){
        this.antecedentsChirurgicaux=antecedentsChirurgicauxNew;
    }
    public String getAllergies(){
        return this.allergies;
    }
    public void setAllergies(String allergiesNew){
        this.allergies=allergiesNew;
    }
    public String getTraitementsEnCours(){
        return this.traitementsEnCours;
    }
    public void setTraitementsEnCours(String traitementsEnCoursNew){
        this.traitementsEnCours=traitementsEnCoursNew;
    }
    public String getHabitudesDeVie(){
        return this.habitudesDeVie;
    }
    public void setHabitudesDeVie(String habitudesDeVieNew){
        this.habitudesDeVie=habitudesDeVieNew;
    }
    public String getAntecedentsFamiliaux(){
        return this.antecedentsFamiliaux;
    }
    public void setAntecedentsFamiliaux(String antecedentsFamiliauxNew){
        this.antecedentsFamiliaux=antecedentsFamiliauxNew;
    }
    
}
