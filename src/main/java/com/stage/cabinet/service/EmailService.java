package com.stage.cabinet.service;

import com.stage.cabinet.entity.RendezVous;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;


    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }


   

    public void envoyerConfirmation(RendezVous rdv) {

        if (rdv.getPatient() == null ||
            rdv.getPatient().getEmail() == null ||
            rdv.getPatient().getEmail().isBlank()) {

            System.out.println(
                "Impossible d'envoyer l'email : email patient manquant"
            );

            return;
        }


        SimpleMailMessage message =
                new SimpleMailMessage();


        message.setTo(
                rdv.getPatient().getEmail()
        );


        message.setSubject(
                "Confirmation de votre rendez-vous"
        );


        message.setText(

            "Bonjour "
            + rdv.getPatient().getPrenom()
            + ",\n\n"

            + "Nous vous informons que votre rendez-vous "
            + "au cabinet médical DocSmart sera le.\n\n"

            + "Date : "
            + rdv.getDate()
            + "\n"

            + "Heure : "
            + rdv.getHeureDebut()
            + " - "
            + rdv.getHeureFin()
            + "\n\n"

            + "Motif : "
            + (rdv.getMotif() != null
                ? rdv.getMotif()
                : "Non précisé")
            + "\n\n"
+"pour confirmer ce rendez-vous veuillez appeler le cabinet sur le num +21674852963 ou confirmer le rendez-vous à travers notre application DocSmart."
            + "Merci pour votre confiance.\n\n"

            + "Cabinet médical DocSmart"
        );


        mailSender.send(message);


        System.out.println(
            "Email de confirmation envoyé à : "
            + rdv.getPatient().getEmail()
        );
    }



    public void envoyerRappel(RendezVous rdv) {

        if (rdv.getPatient() == null ||
            rdv.getPatient().getEmail() == null ||
            rdv.getPatient().getEmail().isBlank()) {

            System.out.println(
                "Impossible d'envoyer le rappel : email patient manquant"
            );

            return;
        }


        SimpleMailMessage message =
                new SimpleMailMessage();


        message.setTo(
                rdv.getPatient().getEmail()
        );


        message.setSubject(
                "Rappel de votre rendez-vous"
        );


        message.setText(

            "Bonjour "
            + rdv.getPatient().getPrenom()
            + ",\n\n"

            + "Nous vous rappelons que votre "
            + "rendez-vous est prévu dans moins de 24 heures.\n\n"

            + "Date : "
            + rdv.getDate()
            + "\n"

            + "Heure : "
            + rdv.getHeureDebut()
            + " - "
            + rdv.getHeureFin()
            + "\n\n"

            + "Motif : "
            + (rdv.getMotif() != null
                ? rdv.getMotif()
                : "Non précisé")
            + "\n\n"

            + "Merci de votre confiance.\n\n"

            + "Cabinet médical"
        );


        mailSender.send(message);


        System.out.println(
            "Rappel envoyé à : "
            + rdv.getPatient().getEmail()
        );
    }
}