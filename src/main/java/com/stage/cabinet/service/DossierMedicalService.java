package com.stage.cabinet.service;

import com.stage.cabinet.entity.DossierMedical;
import com.stage.cabinet.entity.Patient;
import com.stage.cabinet.entity.Medecin;
import com.stage.cabinet.Repository.DossierMedicalRepository;
import com.stage.cabinet.Repository.PatientRepository;
import com.stage.cabinet.Repository.MedecinRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import com.stage.cabinet.dto.DossierMedicalRequest;
import java.util.List;

@Service
public class DossierMedicalService {

    private final DossierMedicalRepository dossierMedicalRepository;
    private final PatientRepository patientRepository;
    private final MedecinRepository medecinRepository;

    public DossierMedicalService(
            DossierMedicalRepository dossierMedicalRepository,
            PatientRepository patientRepository,
            MedecinRepository medecinRepository) {

        this.dossierMedicalRepository =
                dossierMedicalRepository;

        this.patientRepository =
                patientRepository;

        this.medecinRepository =
                medecinRepository;
    }


   public DossierMedical creerDossier(
        DossierMedicalRequest request,
        String emailMedecin) {

    

    Patient patient =
            patientRepository.findById(
                    request.getPatientId()
            ).orElseThrow(() ->
                    new RuntimeException(
                            "Patient introuvable"
                    )
            );


    

    Medecin medecin =
            medecinRepository.findByEmail(
                    emailMedecin
            ).orElseThrow(() ->
                    new RuntimeException(
                            "Médecin connecté introuvable"
                    )
            );



    if (dossierMedicalRepository
            .findByPatient_Id(
                    request.getPatientId()
            )
            .isPresent()) {

        throw new RuntimeException(
                "Ce patient possède déjà un dossier médical"
        );
    }


    

    DossierMedical dossier =
            new DossierMedical();


    dossier.setPatient(patient);

    dossier.setMedecinCreateur(medecin);

    dossier.setDateCreation(
            LocalDate.now()
    );


    dossier.setAntecedentsMedicaux(
            request.getAntecedentsMedicaux()
    );

    dossier.setAntecedentsChirurgicaux(
            request.getAntecedentsChirurgicaux()
    );

    dossier.setAntecedentsFamiliaux(
            request.getAntecedentsFamiliaux()
    );

    dossier.setAllergies(
            request.getAllergies()
    );

    dossier.setTraitementsEnCours(
            request.getTraitementsEnCours()
    );

    dossier.setHabitudesDeVie(
            request.getHabitudesDeVie()
    );


    return dossierMedicalRepository.save(
            dossier
    );
}

    public DossierMedical getDossier(
            Long id) {

        return dossierMedicalRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Dossier médical introuvable"
                        )
                );
    }


    public DossierMedical getDossierParPatient(
            Long patientId) {

        return dossierMedicalRepository
                .findByPatient_Id(patientId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Ce patient ne possède pas encore de dossier médical"
                        )
                );
    }


    public List<DossierMedical> getTousLesDossiers() {

        return dossierMedicalRepository.findAll();
    }


    public DossierMedical modifierDossier(
            Long id,
            String antecedentsMedicaux,
            String antecedentsChirurgicaux,
            String antecedentsFamiliaux,
            String allergies,
            String traitementsEnCours,
            String habitudesDeVie) {

        DossierMedical dossier =
                getDossier(id);


        dossier.setAntecedentsMedicaux(
                antecedentsMedicaux
        );

        dossier.setAntecedentsChirurgicaux(
                antecedentsChirurgicaux
        );

        dossier.setAntecedentsFamiliaux(
                antecedentsFamiliaux
        );

        dossier.setAllergies(
                allergies
        );

        dossier.setTraitementsEnCours(
                traitementsEnCours
        );

        dossier.setHabitudesDeVie(
                habitudesDeVie
        );


        return dossierMedicalRepository.save(
                dossier
        );
    }


    public void supprimerDossier(
            Long id) {

        if (!dossierMedicalRepository
                .existsById(id)) {

            throw new RuntimeException(
                    "Dossier médical introuvable"
            );
        }

        dossierMedicalRepository.deleteById(id);
    }
}