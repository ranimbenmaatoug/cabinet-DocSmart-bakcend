package com.stage.cabinet.service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;


import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.stage.cabinet.Repository.ConsultationRepository;
import com.stage.cabinet.Repository.DocumentMedicalRepository;
import com.stage.cabinet.entity.Consultation;
import com.stage.cabinet.entity.DocumentMedical;

@Service
public class DocumentMedicalService {

    private final DocumentMedicalRepository documentRepository;

    private final ConsultationRepository consultationRepository;


    public DocumentMedicalService(
            DocumentMedicalRepository documentRepository,
            ConsultationRepository consultationRepository) {

        this.documentRepository = documentRepository;
        this.consultationRepository = consultationRepository;
    }


    public DocumentMedical ajouterDocument(
            Long consultationId,
            MultipartFile fichier) throws IOException {

        Consultation consultation =
                consultationRepository.findById(consultationId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Consultation introuvable"
                                )
                        );


        if (fichier.isEmpty()) {

            throw new RuntimeException(
                    "Le fichier est vide"
            );
        }


       String typeFichier = fichier.getContentType();
        if (typeFichier == null || !( typeFichier.equals("application/pdf") 
                || !typeFichier.equals("image/jpeg")
         || !typeFichier.equals("image/png") || 
         !typeFichier.equals("image/webp") )) 
         { throw new RuntimeException
                ( "Type de fichier non autorisé. " + "Formats acceptés : PDF, JPG, JPEG, PNG et WEBP." );
         }
        


        DocumentMedical document =
                new DocumentMedical();

        document.setNomFichier(
                fichier.getOriginalFilename()
        );

        document.setTypeFichier(
                fichier.getContentType()
        );

        document.setDateAjout(
                LocalDateTime.now()
        );

        document.setContenu(
                fichier.getBytes()
        );

        document.setConsultation(
                consultation
        );


        return documentRepository.save(document);
    }


    public List<DocumentMedical> getDocumentsParConsultation(
            Long consultationId) {

        return documentRepository
                .findByConsultationId(consultationId);
    }


    public DocumentMedical getDocument(Long id) {

        return documentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Document introuvable"
                        )
                );
    }


    public void supprimerDocument(Long id) {

        if (!documentRepository.existsById(id)) {

            throw new RuntimeException(
                    "Document introuvable"
            );
        }

        documentRepository.deleteById(id);
    }
}