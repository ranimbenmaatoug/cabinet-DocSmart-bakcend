package com.stage.cabinet.Repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.stage.cabinet.entity.Medecin;

public interface MedecinRepository extends JpaRepository<Medecin, Long> {
    Optional<Medecin> findByEmail(String email);
}
