package com.stage.cabinet.Repository;

import com.stage.cabinet.entity.IndisponibiliteMedecin;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IndisponibiliteMedecinRepository
        extends JpaRepository<IndisponibiliteMedecin, Long> {

    List<IndisponibiliteMedecin> findByMedecinId(Long medecinId);
}