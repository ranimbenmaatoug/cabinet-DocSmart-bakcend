package com.stage.cabinet.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.stage.cabinet.entity.Secretaire;

public interface SecretaireRepository extends JpaRepository<Secretaire, Long> {
    Optional<Secretaire> findByEmail(String email);
}
