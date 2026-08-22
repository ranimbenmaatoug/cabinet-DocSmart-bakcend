package com.stage.cabinet.service;

import com.stage.cabinet.entity.Consultation;
import com.stage.cabinet.entity.DossierMedical;
import com.stage.cabinet.entity.Medecin;
import com.stage.cabinet.Repository.ConsultationRepository;
import com.stage.cabinet.Repository.DossierMedicalRepository;
import com.stage.cabinet.Repository.MedecinRepository;
import com.stage.cabinet.entity.DocumentMedical;
import com.stage.cabinet.Repository.DocumentMedicalRepository;

import com.stage.cabinet.dto.ConsultationDto;
import com.stage.cabinet.dto.DocumentMedicalDto;
import java.util.stream.Collectors;

import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@Service
public class ConsultationService {

    private final ConsultationRepository consultationRepository;
    private final DossierMedicalRepository dossierMedicalRepository;
    private final MedecinRepository medecinRepository;
private final DocumentMedicalRepository documentMedicalRepository;
    public ConsultationService(
            ConsultationRepository consultationRepository,
            DossierMedicalRepository dossierMedicalRepository,
            MedecinRepository medecinRepository,
            DocumentMedicalRepository documentMedicalRepository) {

        this.consultationRepository = consultationRepository;
        this.dossierMedicalRepository = dossierMedicalRepository;
        this.medecinRepository = medecinRepository;
        this.documentMedicalRepository = documentMedicalRepository;
    }


    public Consultation creerConsultation(
        Long dossierMedicalId,
        String emailMedecin,
        String diagnostic,
        String prescription,
        String observations,
        MultipartFile[] fichiers) {

    DossierMedical dossier =
            dossierMedicalRepository
                    .findById(dossierMedicalId)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Dossier médical introuvable"
                            )
                    );

    Medecin medecin =
            medecinRepository
                    .findByEmail(emailMedecin)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Médecin introuvable"
                            )
                    );

    Consultation consultation =
            new Consultation();

    consultation.setDossierMedical(dossier);
    consultation.setMedecin(medecin);
    consultation.setDate(LocalDate.now());
    consultation.setDiagnostic(diagnostic);
    consultation.setPrescription(prescription);
    consultation.setObservations(observations);

    Consultation consultationSauvee =
            consultationRepository.save(consultation);


    if (fichiers != null) {

        for (MultipartFile fichier : fichiers) {

            if (fichier.isEmpty()) {
                continue;
            }

            try {

                DocumentMedical document =
                        new DocumentMedical();

                document.setNomFichier(
                        fichier.getOriginalFilename()
                );

                document.setTypeFichier(
                        fichier.getContentType()
                );

                document.setContenu(
                        fichier.getBytes()
                );

                document.setDateAjout(
                        LocalDateTime.now()
                );

                document.setConsultation(
                        consultationSauvee
                );

                documentMedicalRepository.save(
                        document
                );

            } catch (IOException e) {

                throw new RuntimeException(
                        "Erreur lors de l'enregistrement du fichier : "
                                + fichier.getOriginalFilename()
                );
            }
        }
    }

    return consultationSauvee;
}
    public Consultation getConsultation(Long id) {

    return consultationRepository
            .findWithDocumentsById(id)
            .orElseThrow(() ->
                    new RuntimeException(
                            "Consultation introuvable"
                    )
            );
}


    public List<ConsultationDto> getConsultationsParDossier(
        Long dossierId) {

    List<Consultation> consultations =
            consultationRepository
                    .findByDossierMedicalIdOrderByDateDesc(
                            dossierId
                    );

    return consultations.stream()
            .map(this::convertirEnDTO)
            .collect(Collectors.toList());
}
private ConsultationDto convertirEnDTO(
        Consultation consultation) {

    ConsultationDto dto =
            new ConsultationDto();

    dto.setId(consultation.getId());
    dto.setDate(consultation.getDate());
    dto.setDiagnostic(
            consultation.getDiagnostic()
    );
    dto.setPrescription(
            consultation.getPrescription()
    );
    dto.setObservations(
            consultation.getObservations()
    );

    List<DocumentMedicalDto> documents =
            consultation.getDocuments()
                    .stream()
                    .map(document -> {

                        DocumentMedicalDto documentDTO =
                                new DocumentMedicalDto();

                        documentDTO.setId(
                                document.getId()
                        );

                        documentDTO.setNomFichier(
                                document.getNomFichier()
                        );

                        documentDTO.setTypeFichier(
                                document.getTypeFichier()
                        );

                        documentDTO.setDateAjout(
                                document.getDateAjout()
                        );

                        return documentDTO;
                    })
                    .collect(Collectors.toList());

    dto.setDocuments(documents);

    return dto;
}

    public List<Consultation> getConsultationsParMedecin(
            Long medecinId) {

        return consultationRepository
                .findByMedecinId(medecinId);
    }


    public List<Consultation> getToutesLesConsultations() {

        return consultationRepository.findAll();
    }


    public Consultation modifierConsultation(
            Long id,
            String diagnostic,
            String prescription,
            String observations) {

        Consultation consultation =
                getConsultation(id);


        consultation.setDiagnostic(
                diagnostic
        );

        consultation.setPrescription(
                prescription
        );

        consultation.setObservations(
                observations
        );


        return consultationRepository.save(
                consultation
        );
    }


    public void supprimerConsultation(
            Long id) {

        if (!consultationRepository.existsById(id)) {

            throw new RuntimeException(
                    "Consultation introuvable"
            );
        }

        consultationRepository.deleteById(id);
    }
}