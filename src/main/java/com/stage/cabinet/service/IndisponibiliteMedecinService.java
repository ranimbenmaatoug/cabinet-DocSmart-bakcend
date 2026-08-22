package com.stage.cabinet.service;

import com.stage.cabinet.entity.IndisponibiliteMedecin;
import com.stage.cabinet.entity.Medecin;

import com.stage.cabinet.Repository.IndisponibiliteMedecinRepository;
import com.stage.cabinet.Repository.MedecinRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IndisponibiliteMedecinService {

    private final IndisponibiliteMedecinRepository repository;
    private final MedecinRepository medecinRepository;

    public IndisponibiliteMedecinService(
            IndisponibiliteMedecinRepository repository,
            MedecinRepository medecinRepository) {

        this.repository = repository;
        this.medecinRepository = medecinRepository;
    }

    public IndisponibiliteMedecin ajouter(
            Long medecinId,
            IndisponibiliteMedecin indisponibilite) {

        System.out.println("=================================");
        System.out.println("AJOUT INDISPONIBILITE");
        System.out.println("Medecin ID : " + medecinId);
        System.out.println("Date : " + indisponibilite.getDate());
        System.out.println("Heure début : " + indisponibilite.getHeureDebut());
        System.out.println("Heure fin : " + indisponibilite.getHeureFin());
        Medecin medecin =
                medecinRepository.findById(medecinId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Médecin introuvable"
                                )
                        );

        if (indisponibilite.getDate() == null) {
            throw new RuntimeException(
                    "La date est obligatoire"
            );
        }

        if (indisponibilite.getHeureDebut() == null ||
            indisponibilite.getHeureFin() == null) {

            throw new RuntimeException(
                    "Les heures sont obligatoires"
            );
        }

        if (!indisponibilite.getHeureDebut()
                .isBefore(indisponibilite.getHeureFin())) {

            throw new RuntimeException(
                    "L'heure de début doit être avant l'heure de fin"
            );
        }

        indisponibilite.setMedecin(medecin);

        System.out.println(
                "Médecin associé : " +
                medecin.getId()
        );

        IndisponibiliteMedecin sauvegardee =
                repository.save(indisponibilite);

        System.out.println(
                "ID indisponibilité créée : " +
                sauvegardee.getId()
        );

        System.out.println("=================================");

        return sauvegardee;
    }

    public List<IndisponibiliteMedecin> getParMedecin(
            Long medecinId) {

        return repository.findByMedecinId(medecinId);
    }

    public void supprimer(Long id) {

        IndisponibiliteMedecin indisponibilite =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Indisponibilité introuvable"
                                )
                        );

        repository.delete(indisponibilite);
    }
    public List<IndisponibiliteMedecin> getToutes() {

    return repository.findAll();

}
}