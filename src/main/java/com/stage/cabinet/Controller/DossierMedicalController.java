package com.stage.cabinet.Controller;

import com.stage.cabinet.entity.DossierMedical;
import com.stage.cabinet.service.DossierMedicalService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.stage.cabinet.dto.DossierMedicalRequest;
import org.springframework.security.core.Authentication;

import java.util.List;

@RestController
@RequestMapping("/api/dossier-medical")
@CrossOrigin(origins = "http://localhost:4200")
public class DossierMedicalController {

    private final DossierMedicalService dossierMedicalService;

    public DossierMedicalController(
            DossierMedicalService dossierMedicalService) {

        this.dossierMedicalService =
                dossierMedicalService;
    }


    @PostMapping
public ResponseEntity<?> creerDossier(
        @RequestBody DossierMedicalRequest request,
        Authentication authentication) {

    try {

        String emailMedecin =
                authentication.getName();


        DossierMedical dossier =
                dossierMedicalService.creerDossier(
                        request,
                        emailMedecin
                );


        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(dossier);


    } catch (RuntimeException e) {

        return ResponseEntity
                .badRequest()
                .body(e.getMessage());
    }
}


    @GetMapping("/{id}")
    public ResponseEntity<?> getDossier(
            @PathVariable Long id) {

        try {

            return ResponseEntity.ok(
                    dossierMedicalService.getDossier(id)
            );

        } catch (RuntimeException e) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }


    @GetMapping("/patient/{patientId}")
    public ResponseEntity<?> getDossierParPatient(
            @PathVariable Long patientId) {

        try {

            return ResponseEntity.ok(
                    dossierMedicalService
                            .getDossierParPatient(patientId)
            );

        } catch (RuntimeException e) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }


    @GetMapping
    public ResponseEntity<List<DossierMedical>>
    getTousLesDossiers() {

        return ResponseEntity.ok(
                dossierMedicalService
                        .getTousLesDossiers()
        );
    }


    @PutMapping("/{id}")
    public ResponseEntity<?> modifierDossier(
            @PathVariable Long id,
            @RequestParam(required = false) String antecedentsMedicaux,
            @RequestParam(required = false) String antecedentsChirurgicaux,
            @RequestParam(required = false) String antecedentsFamiliaux,
            @RequestParam(required = false) String allergies,
            @RequestParam(required = false) String traitementsEnCours,
            @RequestParam(required = false) String habitudesDeVie) {

        try {

            DossierMedical dossier =
                    dossierMedicalService.modifierDossier(
                            id,
                            antecedentsMedicaux,
                            antecedentsChirurgicaux,
                            antecedentsFamiliaux,
                            allergies,
                            traitementsEnCours,
                            habitudesDeVie
                    );

            return ResponseEntity.ok(dossier);

        } catch (RuntimeException e) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerDossier(
            @PathVariable Long id) {

        try {

            dossierMedicalService.supprimerDossier(id);

            return ResponseEntity.ok(
                    "Dossier médical supprimé avec succès"
            );

        } catch (RuntimeException e) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
}