package com.stage.cabinet.Controller;

import org.springframework.web.bind.annotation.*;
import com.stage.cabinet.service.MedecinService;
import com.stage.cabinet.entity.Medecin;
import org.springframework.security.core.Authentication;

import java.util.List;

@RequestMapping("/api/medecin")
@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class MedecinController {

    private final MedecinService medecinService;

public MedecinController(MedecinService medecinService) {
        this.medecinService = medecinService;
    }

@GetMapping
public List<Medecin>getToutsLesMedecins() {
    return medecinService.getTousLesMedecins();

}
@GetMapping("/{id}")
    public Medecin getMedecinById(
            @PathVariable Long id) {

        return medecinService.getMedecinById(id);
    }

 @PostMapping
    public Medecin ajouterMedecin(
            @RequestBody Medecin medecin) {

        return medecinService.ajouterMedecin(medecin);
    }

@PutMapping("/{id}")
public Medecin updateMedecin(
        @PathVariable Long id,
        @RequestBody Medecin medecin) {

    return medecinService.modifierMedecin(id, medecin);
}

@DeleteMapping("/{id}")
    public void supprimerMedecin(
            @PathVariable Long id) {

        medecinService.supprimerMedecin(id);
    }

@GetMapping("/me")
public Medecin getMedecinConnecte(
        Authentication authentication) {

    String email = authentication.getName();

    return medecinService.getMedecinByEmail(email);
}


}