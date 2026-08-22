package com.stage.cabinet.service;

import com.stage.cabinet.entity.Patient;
import com.stage.cabinet.Repository.PatientRepository;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;

    public PatientService(
            PatientRepository patientRepository,
            PasswordEncoder passwordEncoder) {

        this.patientRepository = patientRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Patient ajouterPatient(Patient patient) {
         System.out.println("===== PATIENT SERVICE =====");
         System.out.println("Email : " + patient.getEmail());
         System.out.println("Mot de passe reçu : " + patient.getMotDePasse());

        if (patient.getMotDePasse() != null &&
            !patient.getMotDePasse().isBlank()) {

            patient.setMotDePasse(
                    passwordEncoder.encode(
                            patient.getMotDePasse()
                    )
            );
        }

        return patientRepository.save(patient);
    }

    public Patient getPatientById(Long id) {

        return patientRepository
                .findById(id)
                .orElse(null);
    }

    public List<Patient> getTousLesPatients() {

        return patientRepository.findAll();
    }

    public Patient modifierPatient(
            long id,
            Patient patientmodifie) {

        Patient patient =
                patientRepository
                        .findById(id)
                        .orElse(null);

        if (patient == null) {
            return null;
        }

        patient.setNom(
                patientmodifie.getNom()
        );

        patient.setPrenom(
                patientmodifie.getPrenom()
        );

        patient.setDateNaissance(
                patientmodifie.getDateNaissance()
        );

        patient.setSexe(
                patientmodifie.getSexe()
        );

        patient.setTelephone(
                patientmodifie.getTelephone()
        );

        patient.setEmail(
                patientmodifie.getEmail()
        );

        patient.setAdresse(
                patientmodifie.getAdresse()
        );

        // On ne change le mot de passe
        // que si un nouveau est fourni
        if (patientmodifie.getMotDePasse() != null &&
            !patientmodifie.getMotDePasse().isBlank()) {

            patient.setMotDePasse(
                    passwordEncoder.encode(
                            patientmodifie.getMotDePasse()
                    )
            );
        }

        return patientRepository.save(patient);
    }

    public void supprimerPatient(Long id) {

        patientRepository.deleteById(id);
    }
}