package com.stage.cabinet.Controller;

import com.stage.cabinet.entity.Consultation;
import com.stage.cabinet.service.ConsultationService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.security.core.Authentication;
import com.stage.cabinet.dto.ConsultationDto;

import java.util.List;

@RestController
@RequestMapping("/api/consultation")
@CrossOrigin(origins = "http://localhost:4200")
public class ConsultationController {

    private final ConsultationService consultationService;

    public ConsultationController(
            ConsultationService consultationService) {

        this.consultationService =
                consultationService;
    }


    @PostMapping
public ResponseEntity<?> creerConsultation(
        @RequestParam Long dossierMedicalId,
        @RequestParam(required = false) String diagnostic,
        @RequestParam(required = false) String prescription,
        @RequestParam(required = false) String observations,
        @RequestParam(value = "fichiers", required = false) MultipartFile[] fichiers,

        Authentication authentication) {

    try {

        String emailMedecin =
                authentication.getName();

        Consultation consultation =
                consultationService.creerConsultation(
                        dossierMedicalId,
                        emailMedecin,
                        diagnostic,
                        prescription,
                        observations,
                        fichiers
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(consultation);

    } catch (RuntimeException e) {

        return ResponseEntity
                .badRequest()
                .body(e.getMessage());
    }
}

    @GetMapping("/{id}")
    public ResponseEntity<?> getConsultation(
            @PathVariable Long id) {

        try {

            return ResponseEntity.ok(
                    consultationService
                            .getConsultation(id)
            );

        } catch (RuntimeException e) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }


    @GetMapping("/dossier-medical/{dossierId}")
public ResponseEntity<List<ConsultationDto>>
getConsultationsParDossier(
        @PathVariable Long dossierId) {

    return ResponseEntity.ok(
            consultationService
                    .getConsultationsParDossier(
                            dossierId
                    )
    );
}


    @GetMapping("/medecin/{medecinId}")
    public ResponseEntity<List<Consultation>>
    getConsultationsParMedecin(
            @PathVariable Long medecinId) {

        return ResponseEntity.ok(
                consultationService
                        .getConsultationsParMedecin(
                                medecinId
                        )
        );
    }


   @GetMapping
    public ResponseEntity<List<Consultation>>
    getToutesLesConsultations() {

        return ResponseEntity.ok(
                consultationService
                        .getToutesLesConsultations()
        );
    }


   @PutMapping("/{id}")
    public ResponseEntity<?> modifierConsultation(
            @PathVariable Long id,
            @RequestParam(required = false) String diagnostic,
            @RequestParam(required = false) String prescription,
            @RequestParam(required = false) String observations) {

        try {

            Consultation consultation =
                    consultationService
                            .modifierConsultation(
                                    id,
                                    diagnostic,
                                    prescription,
                                    observations
                            );

            return ResponseEntity.ok(consultation);

        } catch (RuntimeException e) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerConsultation(
            @PathVariable Long id) {

        try {

            consultationService
                    .supprimerConsultation(id);

            return ResponseEntity.ok(
                    "Consultation supprimée avec succès"
            );

        } catch (RuntimeException e) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
}