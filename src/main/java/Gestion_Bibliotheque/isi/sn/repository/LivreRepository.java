package Gestion_Bibliotheque.isi.sn.repository;

import Gestion_Bibliotheque.isi.sn.entity.Livre;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LivreRepository extends JpaRepository<Livre, Long> {

    boolean existsByIsbn(String isbn);
    Livre findByIsbn(String isbn);
    List<Livre> findByAuteurId(Long auteurId); ;
    Livre findByTitreContainingIgnoreCase(String  titre);

    void deleteAllByAuteurId(Long id);
}
