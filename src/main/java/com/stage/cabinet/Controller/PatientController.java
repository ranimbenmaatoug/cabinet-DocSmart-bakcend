package com.stage.cabinet.Controller;

import com.stage.cabinet.entity.Patient;
import com.stage.cabinet.service.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patient")
@CrossOrigin(origins = "http://localhost:4200")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Patient ajouterPatient(@RequestBody Patient patient) {
        System.out.println("===== CONTROLLER =====");
    System.out.println("Email : " + patient.getEmail());
    System.out.println("Mot de passe : " + patient.getMotDePasse());
        return patientService.ajouterPatient(patient);
    }
    @GetMapping
public List<Patient> getTousLesPatients() {
    return patientService.getTousLesPatients();
}
    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id) {
        return patientService.getPatientById(id);
    }
    @PutMapping("/{id}")
public Patient updatePatient(
        @PathVariable Long id,
        @RequestBody Patient patient) {

    return patientService.modifierPatient(id, patient);
}
@DeleteMapping("/{id}")
public void supprimerPatient(@PathVariable Long id) {
    patientService.supprimerPatient(id);
}
    
}