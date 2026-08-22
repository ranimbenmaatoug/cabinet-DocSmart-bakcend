package com.stage.cabinet.service;

import com.stage.cabinet.entity.Medecin;
import com.stage.cabinet.Repository.MedecinRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedecinService {

    private final MedecinRepository medecinRepository;
    private final PasswordEncoder passwordEncoder;

    public MedecinService(
        MedecinRepository medecinRepository,
        PasswordEncoder passwordEncoder) {

    this.medecinRepository = medecinRepository;
    this.passwordEncoder = passwordEncoder;
}



    public Medecin ajouterMedecin(Medecin medecin) {

    medecin.setMotDePasse(
        passwordEncoder.encode(
            medecin.getMotDePasse()
        )
    );

    return medecinRepository.save(medecin);
}


    public List<Medecin> getTousLesMedecins() {

        return medecinRepository.findAll();
    }



    public Medecin getMedecinById(Long id) {

        return medecinRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Médecin introuvable"
                        )
                );
    }



    public Medecin modifierMedecin(
            Long id,
            Medecin medecinModifie) {

        Medecin medecin =
                medecinRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Médecin introuvable"
                                )
                        );

        medecin.setNom(medecinModifie.getNom());
        medecin.setPrenom(medecinModifie.getPrenom());
        medecin.setEmail(medecinModifie.getEmail());
        medecin.setNumeroTelephone(medecinModifie.getNumeroTelephone());
        medecin.setSpecialite(medecinModifie.getSpecialite());

        return medecinRepository.save(medecin);
    }

    public Medecin getMedecinByEmail(String email) {

    return medecinRepository.findByEmail(email)
            .orElseThrow(() ->
                    new RuntimeException(
                            "Médecin introuvable"
                    )
            );
}


    public void supprimerMedecin(Long id) {

        if (!medecinRepository.existsById(id)) {

            throw new RuntimeException(
                    "Médecin introuvable"
            );
        }

        medecinRepository.deleteById(id);
    }
}
