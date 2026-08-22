package com.stage.cabinet.service;

import com.stage.cabinet.entity.Patient;
import com.stage.cabinet.entity.RendezVous;
import com.stage.cabinet.Repository.PatientRepository;
import com.stage.cabinet.Repository.RendezVousRepository;
import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class RendezVousService {

    private final RendezVousRepository rendezVousRepository;
    private final PatientRepository patientRepository;
private final EmailService emailService;

    public RendezVousService(
            RendezVousRepository rendezVousRepository,
            PatientRepository patientRepository,
        EmailService emailService) {

        this.rendezVousRepository = rendezVousRepository;
        this.patientRepository = patientRepository;
        this.emailService=emailService;
    }

    public List<RendezVous> getRendezVousParPatient(
        Long patientId) {

    return rendezVousRepository
            .findByPatientId(patientId);
}

    public RendezVous ajouterRendezVous(
            RendezVous rendezVous) {

        if (rendezVous.getPatient() == null ||
            rendezVous.getPatient().getId() == null) {

            throw new RuntimeException(
                "Le patient est obligatoire"
            );
        }


        Long patientId =
                rendezVous.getPatient().getId();


        Patient patient =
                patientRepository.findById(patientId)
                        .orElseThrow(() ->
                            new RuntimeException(
                                "Patient introuvable"
                            )
                        );


        rendezVous.setPatient(patient);


        if (rendezVous.getStatut() == null ||
            rendezVous.getStatut().isBlank()) {

            rendezVous.setStatut("EN ATTENTE");
        }
 rendezVous.setRappelEnvoye(false);

RendezVous rendezVousSauvegarde =
            rendezVousRepository.save(rendezVous);


    emailService.envoyerConfirmation(
            rendezVousSauvegarde
    );


    return rendezVousSauvegarde;    }


public List<RendezVous> getTousLesRendezVous() {
    return rendezVousRepository.findAll();
}

public RendezVous modifierStatutPatient(
        Long id,
        String nouveauStatut) {

    RendezVous rendezVous =
            rendezVousRepository.findById(id)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Rendez-vous introuvable"
                            )
                    );

    if (!nouveauStatut.equals("CONFIRME") &&
        !nouveauStatut.equals("ANNULE")) {

        throw new RuntimeException(
                "Le patient peut uniquement confirmer ou annuler un rendez-vous."
        );
    }

    if ("ANNULE".equals(rendezVous.getStatut())) {

        throw new RuntimeException(
                "Ce rendez-vous est déjà annulé."
        );
    }

    if ("TERMINE".equals(rendezVous.getStatut())) {

        throw new RuntimeException(
                "Ce rendez-vous est déjà terminé."
        );
    }

    rendezVous.setStatut(nouveauStatut);

    return rendezVousRepository.save(rendezVous);
}

public RendezVous getRendezVousById(Long id) {

    return rendezVousRepository.findById(id)
            .orElseThrow(() ->
                new RuntimeException(
                    "Rendez-vous introuvable"
                )
            );
}
public RendezVous modifierRendezVous(
        Long id,
        String nouveauStatut,
        LocalTime heureDebut,
        LocalTime heureFin) {

    RendezVous rendezVousNouveau =
            rendezVousRepository.findById(id)
                    .orElseThrow(() ->
                        new RuntimeException(
                            "Rendez-vous introuvable"
                        )
                    );


    rendezVousNouveau.setStatut(
            nouveauStatut
    );


    rendezVousNouveau.setHeureDebut(
            heureDebut
    );


    rendezVousNouveau.setHeureFin(
            heureFin
    );


    
    rendezVousNouveau.setRappelEnvoye(false);


    return rendezVousRepository.save(
            rendezVousNouveau
    );
}
}