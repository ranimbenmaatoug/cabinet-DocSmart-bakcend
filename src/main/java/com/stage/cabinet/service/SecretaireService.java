package com.stage.cabinet.service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.stage.cabinet.entity.Secretaire;
import com.stage.cabinet.Repository.SecretaireRepository;
import java.util.List;


@Service
public class SecretaireService {
   private SecretaireRepository secretaireRepository;
   private final PasswordEncoder passwordEncoder;

    public SecretaireService(
        SecretaireRepository secretaireRepository,
        PasswordEncoder passwordEncoder) {

    this.secretaireRepository = secretaireRepository;
    this.passwordEncoder = passwordEncoder;
}

    public Secretaire ajouterSecretaire(
        Secretaire secretaire) {

    secretaire.setMotDePasse(
        passwordEncoder.encode(
            secretaire.getMotDePasse()
        )
    );

    return secretaireRepository.save(secretaire);
}
    public List<Secretaire> getToutesLesSecretaires() {

        return secretaireRepository.findAll();
    }


    public Secretaire getSecretaireById(Long id) {
        return secretaireRepository.findById(id).orElse(null);
    }
     public Secretaire modifierSecretaire(
            Long id,
            Secretaire secretaireModifiee) {

        Secretaire secretaire =
                secretaireRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Secrétaire introuvable"
                                )
                        );

        secretaire.setNom(secretaireModifiee.getNom());
        secretaire.setPrenom(secretaireModifiee.getPrenom());
        secretaire.setEmail(secretaireModifiee.getEmail());
        secretaire.setNumeroTelephone(secretaireModifiee.getNumeroTelephone());

        return secretaireRepository.save(secretaire);
    }

    public void supprimerSecretaire(Long id) {

        if (!secretaireRepository.existsById(id)) {

            throw new RuntimeException(
                    "Secrétaire introuvable"
            );
        }

        secretaireRepository.deleteById(id);
    }
}
