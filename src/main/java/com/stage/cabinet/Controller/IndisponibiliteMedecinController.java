package com.stage.cabinet.Controller;

import com.stage.cabinet.entity.IndisponibiliteMedecin;
import com.stage.cabinet.service.IndisponibiliteMedecinService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/indisponibilites")
@CrossOrigin(origins = "http://localhost:4200")
public class IndisponibiliteMedecinController {

    private final IndisponibiliteMedecinService service;


    public IndisponibiliteMedecinController(
            IndisponibiliteMedecinService service) {

        this.service = service;
    }


    @PostMapping("/medecin/{medecinId}")
    public ResponseEntity<?> ajouter(
            @PathVariable Long medecinId,
            @RequestBody IndisponibiliteMedecin indisponibilite) {

        try {

            return ResponseEntity.ok(
                    service.ajouter(
                            medecinId,
                            indisponibilite
                    )
            );

        } catch (RuntimeException e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }


    @GetMapping("/medecin/{medecinId}")
    public ResponseEntity<List<IndisponibiliteMedecin>>
    getParMedecin(
            @PathVariable Long medecinId) {

        return ResponseEntity.ok(
                service.getParMedecin(medecinId)
        );
    }

    @GetMapping
public ResponseEntity<List<IndisponibiliteMedecin>> getToutes() {

    return ResponseEntity.ok(
        service.getToutes()
    );
}

    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimer(
            @PathVariable Long id) {

        try {

            service.supprimer(id);

            return ResponseEntity.ok(
                    "Indisponibilité supprimée"
            );

        } catch (RuntimeException e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }
}