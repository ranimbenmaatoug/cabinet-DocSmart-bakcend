package com.stage.cabinet.Controller;

import com.stage.cabinet.entity.RendezVous;
import com.stage.cabinet.service.RendezVousService;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/rendez-vous")
@CrossOrigin(origins = "http://localhost:4200")
public class RendezVousController {

    private final RendezVousService rendezVousService;


    public RendezVousController(
            RendezVousService rendezVousService) {

        this.rendezVousService = rendezVousService;
    }
    @GetMapping("/patient/{patientId}")
public ResponseEntity<List<RendezVous>>
getRendezVousParPatient(
        @PathVariable Long patientId) {

    return ResponseEntity.ok(
            rendezVousService
                    .getRendezVousParPatient(patientId)
    );
}


    @PostMapping
    public ResponseEntity<?> ajouterRendezVous(
            @RequestBody RendezVous rendezVous) {

        try {

            RendezVous nouveauRendezVous =
                    rendezVousService
                            .ajouterRendezVous(rendezVous);

            return ResponseEntity.ok(
                    nouveauRendezVous
            );

        } catch (RuntimeException e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());

        }

    }
    @GetMapping
public ResponseEntity<List<RendezVous>> getTousLesRendezVous() {

    return ResponseEntity.ok(
        rendezVousService.getTousLesRendezVous()
    );
}
@GetMapping("/{id}")
public ResponseEntity<?> getRendezVousById(
        @PathVariable Long id) {

    try {

        RendezVous rendezVous =
                rendezVousService.getRendezVousById(id);

        return ResponseEntity.ok(rendezVous);

    } catch (RuntimeException e) {

        return ResponseEntity
                .notFound()
                .build();
    }
}
@PutMapping("/{id}")
public ResponseEntity<?> modifierRendezVous(
        @PathVariable Long id,
        @RequestParam String statut,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
        LocalTime heureDebut,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
        LocalTime heureFin){

    try {

        RendezVous rendezVous =
                rendezVousService.modifierRendezVous(
                        id,
                        statut,
                        heureDebut,
                        heureFin
                );

        return ResponseEntity.ok(rendezVous);

    } catch (RuntimeException e) {

        return ResponseEntity
                .notFound()
                .build();
    }
}
@PutMapping("/{id}/statut")
public ResponseEntity<?> modifierStatutPatient(
        @PathVariable Long id,
        @RequestParam String statut) {

    try {

        RendezVous rendezVous =
                rendezVousService.modifierStatutPatient(
                        id,
                        statut
                );

        return ResponseEntity.ok(rendezVous);

    } catch (RuntimeException e) {

        return ResponseEntity
                .badRequest()
                .body(e.getMessage());
    }
}
}