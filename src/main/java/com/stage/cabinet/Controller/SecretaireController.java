package com.stage.cabinet.Controller;

import org.springframework.web.bind.annotation.*;
import com.stage.cabinet.service.SecretaireService;
import com.stage.cabinet.entity.Secretaire;
import java.util.List;

@RestController
@RequestMapping("/api/secretaire")
@CrossOrigin(origins = "http://localhost:4200")
public class SecretaireController {

    SecretaireService secretaireService;
    public SecretaireController(SecretaireService secretaireService) {
        this.secretaireService = secretaireService;
    }

    @GetMapping
    public List<Secretaire> getToutsLesSecretaires() {
        return secretaireService.getToutesLesSecretaires();
    }

    @GetMapping("/{id}")
    public Secretaire getSecretaireById(
            @PathVariable Long id) {

        return secretaireService.getSecretaireById(id);
    }

    @PutMapping("/{id}")
    public Secretaire modifierSecretaire(
            @PathVariable Long id,
            @RequestBody Secretaire secretaire) {

        return secretaireService
                .modifierSecretaire(
                        id,
                        secretaire
                );
    }
    
    @PostMapping
    public Secretaire ajouterSecretaire(
            @RequestBody Secretaire secretaire) {

        return secretaireService.ajouterSecretaire(secretaire);
    }   
    
@DeleteMapping("/{id}")
    public void supprimerSecretaire(
            @PathVariable Long id) {

        secretaireService
                .supprimerSecretaire(id);
    }


}
