package com.stage.cabinet.Controller;

import com.stage.cabinet.entity.DocumentMedical;
import com.stage.cabinet.service.DocumentMedicalService;
import com.stage.cabinet.Repository.DocumentMedicalRepository;


import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/document-medical")
@CrossOrigin(origins = "http://localhost:4200")
public class DocumentMedicalController {

    private final DocumentMedicalService documentMedicalService;
    private final DocumentMedicalRepository documentMedicalRepository;


    public DocumentMedicalController(
            DocumentMedicalService documentMedicalService,
            DocumentMedicalRepository documentMedicalRepository) {

        this.documentMedicalService = documentMedicalService;
        this.documentMedicalRepository = documentMedicalRepository;
    }


    @PostMapping(
            value = "/consultation/{consultationId}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<?> ajouterDocument(
            @PathVariable Long consultationId,
            @RequestParam("fichier") MultipartFile fichier) {

        try {

            DocumentMedical document =
                    documentMedicalService.ajouterDocument(
                            consultationId,
                            fichier
                    );

            return ResponseEntity.ok(document);

        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }


    @GetMapping("/consultation/{consultationId}")
    public ResponseEntity<List<DocumentMedical>>
    getDocumentsParConsultation(
            @PathVariable Long consultationId) {

        return ResponseEntity.ok(
                documentMedicalService
                        .getDocumentsParConsultation(
                                consultationId
                        )
        );
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> getDocument(
            @PathVariable Long id) {

        try {

            DocumentMedical document =
                    documentMedicalService.getDocument(id);

            return ResponseEntity.ok()
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "inline; filename=\"" +
                                    document.getNomFichier() +
                                    "\""
                    )
                    .contentType(
                            MediaType.parseMediaType(
                                    document.getTypeFichier()
                            )
                    )
                    .body(document.getContenu());

        } catch (RuntimeException e) {

            return ResponseEntity
                    .notFound()
                    .build();
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerDocument(
            @PathVariable Long id) {

        try {

            documentMedicalService
                    .supprimerDocument(id);

            return ResponseEntity.ok(
                    "Document supprimé avec succès"
            );

        } catch (RuntimeException e) {

            return ResponseEntity
                    .notFound()
                    .build();
        }
    }



    @GetMapping("/{id}/telecharger")
    public ResponseEntity<byte[]> telechargerDocument(
            @PathVariable Long id) {

        DocumentMedical document =
                documentMedicalRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Document médical introuvable"
                                )
                        );

        String type =
                document.getTypeFichier();

        MediaType mediaType;

        try {
            mediaType =
                    type != null
                            ? MediaType.parseMediaType(type)
                            : MediaType.APPLICATION_OCTET_STREAM;
        } catch (Exception e) {
            mediaType =
                    MediaType.APPLICATION_OCTET_STREAM;
        }

        return ResponseEntity.ok()
                .contentType(mediaType)
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" +
                                document.getNomFichier() +
                                "\""
                )
                .body(document.getContenu());
    }
}
