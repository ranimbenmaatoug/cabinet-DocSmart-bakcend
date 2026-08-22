package com.stage.cabinet.Repository;

import com.stage.cabinet.entity.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import java.util.List;
import java.util.Optional;


public interface ConsultationRepository
        extends JpaRepository<Consultation, Long> {

    List<Consultation> findByDossierMedicalId(Long dossierMedicalId);

    List<Consultation> findByMedecinId(Long medecinId);

    List<Consultation> findByDossierMedicalIdOrderByDateDesc(
            Long dossierMedicalId
    );
    @EntityGraph(attributePaths = {
        "documents"
})
Optional<Consultation> findWithDocumentsById(Long id);
}