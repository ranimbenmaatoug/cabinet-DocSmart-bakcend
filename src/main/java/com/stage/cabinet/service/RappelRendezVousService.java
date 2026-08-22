package com.stage.cabinet.service;

import com.stage.cabinet.entity.RendezVous;
import com.stage.cabinet.Repository.RendezVousRepository;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RappelRendezVousService {

    private final RendezVousRepository rendezVousRepository;

    private final EmailService emailService;


    public RappelRendezVousService(
            RendezVousRepository rendezVousRepository,
            EmailService emailService) {

        this.rendezVousRepository =
                rendezVousRepository;

        this.emailService =
                emailService;
    }


    @Scheduled(fixedRate = 60000)
    public void verifierRendezVous() {

        LocalDateTime maintenant =
                LocalDateTime.now();


        LocalDateTime dans24Heures =
                maintenant.plusHours(24);


        List<RendezVous> rendezVous =
                rendezVousRepository.findAll();


        for (RendezVous rdv : rendezVous) {

            if (rdv.getDate() == null ||
                rdv.getHeureDebut() == null) {

                continue;
            }


            LocalDateTime dateHeureRdv =
                    LocalDateTime.of(
                            rdv.getDate(),
                            rdv.getHeureDebut()
                    );


            

            if (
                dateHeureRdv.isAfter(maintenant)
                &&
                !dateHeureRdv.isAfter(dans24Heures)
                &&
                !rdv.isRappelEnvoye()
            ) {

                try {

                    emailService.envoyerRappel(rdv);


                    rdv.setRappelEnvoye(true);


                    rendezVousRepository.save(rdv);


                    System.out.println(
                        "Rappel envoyé pour le RDV : "
                        + rdv.getId()
                    );

                } catch (Exception e) {

                    System.err.println(
                        "Erreur envoi rappel RDV "
                        + rdv.getId()
                        + " : "
                        + e.getMessage()
                    );

                }
            }
        }
    }
}