package Gestion_Bibliotheque.isi.sn.controller;

import Gestion_Bibliotheque.isi.sn.dto.LivreRequest;
import Gestion_Bibliotheque.isi.sn.dto.LivreResponse;
import Gestion_Bibliotheque.isi.sn.service.LivreServiceImplementation;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livres")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Livres-API", description = "Liste des API pour la gestion CRUD des Livres")
public class LivreController {

    private final LivreServiceImplementation livreService;

    @Operation(summary = "Création d'un livre")
    @PostMapping
    public ResponseEntity<LivreResponse> createLivre(@RequestBody @Valid LivreRequest livreRequest) {
        log.info("Début de la création d'un nouveau livre");
        LivreResponse createdLivre = livreService.createLivre(livreRequest);
        log.info("Livre créé avec succès");
        return ResponseEntity.status(HttpStatus.CREATED).body(createdLivre);
    }

    @Operation(summary = "Affichage de la liste des livres enregistrés dans la bibliothèque")
    @GetMapping
    public ResponseEntity<List<LivreResponse>> getAllLivres() {
        log.info("Récupération de la liste complète des livres");
        List<LivreResponse> livres = livreService.getAllLivre();
        log.info("Liste des livres récupérée avec succès");
        return ResponseEntity.ok(livres);
    }

    @Operation(summary = "Affichage d'un livre spécifique grâce à son identifiant")
    @GetMapping("/{id}")
    public ResponseEntity<LivreResponse> getLivreById(@PathVariable Long id) {
        log.info("Recherche d'un livre spécifique");
        LivreResponse livre = livreService.getLivreById(id);
        log.info("Livre trouvé");
        return ResponseEntity.ok(livre);
    }

    @Operation(summary = "Modification d'un livre")
    @PutMapping("/{id}")
    public ResponseEntity<LivreResponse> updateLivre(@PathVariable Long id, @RequestBody @Valid LivreRequest livreRequest) {
        log.info("Début de la mise à jour d'un livre existant");
        LivreResponse updatedLivre = livreService.updateLivre(id, livreRequest);
        log.info("Livre mis à jour avec succès");
        return ResponseEntity.ok(updatedLivre);
    }

    @Operation(summary = "Suppression d'un livre")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivre(@PathVariable Long id) {
        log.info("Début de la suppression d'un livre");
        livreService.deletelivre(id);
        log.info("Livre supprimé avec succès");
        return ResponseEntity.noContent().build();
    }
}
