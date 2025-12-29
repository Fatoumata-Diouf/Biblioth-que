package Gestion_Bibliotheque.isi.sn.repository;

import Gestion_Bibliotheque.isi.sn.entity.Auteur;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuteurRepository extends JpaRepository<Auteur, Long> {

    boolean existsByEmail(String email);
    Auteur findByEmail(String email);
    List<Auteur> findByNationalite(String nationalite);

}
