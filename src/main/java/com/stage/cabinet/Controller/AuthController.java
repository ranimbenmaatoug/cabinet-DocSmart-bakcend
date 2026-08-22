package com.stage.cabinet.Controller;

import com.stage.cabinet.dto.LoginRequest;
import com.stage.cabinet.dto.LoginResponse;
import com.stage.cabinet.entity.Medecin;
import com.stage.cabinet.entity.Secretaire;
import com.stage.cabinet.entity.Patient;
import com.stage.cabinet.Repository.MedecinRepository;
import com.stage.cabinet.Repository.PatientRepository;
import com.stage.cabinet.Repository.SecretaireRepository;
import com.stage.cabinet.service.JwtService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final PatientRepository patientRepository;

    private final MedecinRepository medecinRepository;

    private final SecretaireRepository secretaireRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;


    public AuthController(
            MedecinRepository medecinRepository,
            SecretaireRepository secretaireRepository,
            PatientRepository patientRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.medecinRepository =
                medecinRepository;

        this.secretaireRepository =
                secretaireRepository;
        this.patientRepository =
                 patientRepository;

        this.passwordEncoder =
                passwordEncoder;

        this.jwtService =
                jwtService;
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request) {


        

        Optional<Medecin> medecin =
                medecinRepository.findByEmail(
                    request.getEmail()
                );


        if (medecin.isPresent()) {

            Medecin m = medecin.get();


            if (
                passwordEncoder.matches(
                    request.getMotDePasse(),
                    m.getMotDePasse()
                )
            ) {

                String token =
                    jwtService.generateToken(
                        m.getId(),
                        m.getEmail(),
                        "MEDECIN"
                    );


                return ResponseEntity.ok(

                    new LoginResponse(
                        token,
                        m.getId(),
                        m.getNom(),
                        m.getPrenom(),
                        m.getEmail(),
                        "MEDECIN"
                    )

                );
            }
        }


       

        Optional<Secretaire> secretaire =
                secretaireRepository.findByEmail(
                    request.getEmail()
                );


        if (secretaire.isPresent()) {

            Secretaire s =
                secretaire.get();


            if (
                passwordEncoder.matches(
                    request.getMotDePasse(),
                    s.getMotDePasse()
                )
            ) {

                String token =
                    jwtService.generateToken(
                        s.getId(),
                        s.getEmail(),
                        "SECRETAIRE"
                    );


                return ResponseEntity.ok(

                    new LoginResponse(
                        token,
                        s.getId(),
                        s.getNom(),
                        s.getPrenom(),
                        s.getEmail(),
                        "SECRETAIRE"
                    )

                );
            }
        }

         Optional<Patient> patient =
                patientRepository.findByEmail(
                    request.getEmail()
                );


        if (patient.isPresent()) {

            Patient p =
                patient.get();


            if (
                passwordEncoder.matches(
                    request.getMotDePasse(),
                    p.getMotDePasse()
                )
            ) {

                String token =
                    jwtService.generateToken(
                        p.getId(),
                        p.getEmail(),
                        "PATIENT"
                    );


                return ResponseEntity.ok(

                    new LoginResponse(
                        token,
                        p.getId(),
                        p.getNom(),
                        p.getPrenom(),
                        p.getEmail(),
                        "PATIENT"
                    )

                );
            }
        }


        return ResponseEntity
            .status(HttpStatus.UNAUTHORIZED)
            .body("Email ou mot de passe incorrect");
    }
}