package com.stage.cabinet.Repository;

import com.stage.cabinet.entity.DocumentMedical;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentMedicalRepository
        extends JpaRepository<DocumentMedical, Long> {

    List<DocumentMedical> findByConsultationId(
            Long consultationId
    );
}