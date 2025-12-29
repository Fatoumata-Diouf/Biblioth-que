package Gestion_Bibliotheque.isi.sn.controller;

import Gestion_Bibliotheque.isi.sn.dto.AuteurRequest;
import Gestion_Bibliotheque.isi.sn.dto.AuteurResponse;
import Gestion_Bibliotheque.isi.sn.dto.LivreResponse;
import Gestion_Bibliotheque.isi.sn.service.AuteurServiceImplementation;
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
@RequestMapping("/auteurs")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Auteurs-API", description = "Liste des API pour la gestion CRUD des Auteurs")
public class AuteurController {

    private final AuteurServiceImplementation auteurService;

    @Operation(summary = "Création d'un auteur")
    @PostMapping
    public ResponseEntity<AuteurResponse> createAuteur(@RequestBody @Valid AuteurRequest auteurRequest) {
        log.info("Début de la création d'un nouvel auteur");
        AuteurResponse auteurResponse = auteurService.createAuteur(auteurRequest);
        log.info("Auteur créé avec succès");
        return ResponseEntity.status(HttpStatus.CREATED).body(auteurResponse);
    }

    @Operation(summary = "Affichage de la liste des Auteurs")
    @GetMapping
    public ResponseEntity<List<AuteurResponse>> getAllAuteur() {
        log.info("Récupération de la liste de tous les auteurs");
        List<AuteurResponse> auteurs = auteurService.getAllAuteur();
        log.info("Liste des auteurs récupérée avec succès");
        return ResponseEntity.ok(auteurs);
    }

    @Operation(summary = "Affichage d'un auteur spécifique")
    @GetMapping("/{id}")
    public ResponseEntity<AuteurResponse> getAuteurById(@PathVariable Long id) {
        log.info("Recherche d'un auteur spécifique");
        AuteurResponse auteur = auteurService.getAuteurById(id);
        log.info("Auteur trouvé");
        return ResponseEntity.ok(auteur);
    }

    @Operation(summary = "Modification d'un auteur")
    @PutMapping("/{id}")
    public ResponseEntity<AuteurResponse> updateAuteur(@PathVariable Long id, @RequestBody @Valid AuteurRequest auteurRequest) {
        log.info("Début de la mise à jour des informations d'un auteur");
        AuteurResponse updatedAuteur = auteurService.updateAuteur(id, auteurRequest);
        log.info("Mise à jour réussie");
        return ResponseEntity.ok(updatedAuteur);
    }

    @Operation(summary = "Suppression d'un auteur")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuteur(@PathVariable Long id) {
        log.info("Début de la suppression d'un auteur");
        auteurService.deleteAuteur(id);
        log.info("Auteur supprimé avec succès");
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Affichage des livres d'un auteur spécifique")
    @GetMapping("/{id}/livres")
    public ResponseEntity<List<LivreResponse>> getBooksByAuthor(@PathVariable Long id) {
        log.info("Récupération des livres pour un auteur spécifique");
        List<LivreResponse> livres = auteurService.getBooksByAuthor(id);
        log.info("Livres récupérés avec succès");
        return ResponseEntity.ok(livres);
    }
}
