package Gestion_Bibliotheque.isi.sn.service;

import Gestion_Bibliotheque.isi.sn.dto.LivreRequest;
import Gestion_Bibliotheque.isi.sn.dto.LivreResponse;
import Gestion_Bibliotheque.isi.sn.entity.Auteur;
import Gestion_Bibliotheque.isi.sn.entity.Livre;
import Gestion_Bibliotheque.isi.sn.exceptions.DuplicateResourceException;
import Gestion_Bibliotheque.isi.sn.exceptions.ResourceNotFoundException;
import Gestion_Bibliotheque.isi.sn.mapper.LivreMapper;
import Gestion_Bibliotheque.isi.sn.repository.AuteurRepository;
import Gestion_Bibliotheque.isi.sn.repository.LivreRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class LivreServiceImplementation implements LivreInterface {

    private final LivreRepository livreRepository;
    private final AuteurRepository auteurRepository;
    private final LivreMapper livreMapper;

    @Override
    @Transactional
    @CacheEvict(value = "livres", allEntries = true)
    public LivreResponse createLivre(LivreRequest livreRequest) {
        log.info("Début de la transaction : création d’un livre");

        // Vérification des champs obligatoires
        if (livreRequest.getTitre() == null || livreRequest.getIsbn() == null ||
                livreRequest.getNombrePages() == null || livreRequest.getAuteurId() == null) {
            log.error("Les champs obligatoires (titre, isbn, nombrePages, auteurId) doivent être remplis");
            throw new ResourceNotFoundException("Les champs titre, isbn, nombrePages et auteurId sont obligatoires");
        }

        // Vérification de l’auteur
        Auteur auteur = auteurRepository.findById(livreRequest.getAuteurId())
                .orElseThrow(() -> {
                    log.error("Auteur non trouvé");
                    return new ResourceNotFoundException("Auteur non trouvé avec ID : " + livreRequest.getAuteurId());
                });

        // Vérification du doublon ISBN
        if (livreRepository.existsByIsbn(livreRequest.getIsbn())) {
            log.error("Un livre avec cet ISBN existe déjà");
            throw new DuplicateResourceException("Un livre avec cet ISBN existe déjà !");
        }

        // Sauvegarde
        Livre livre = livreMapper.entityLivre(livreRequest);
        livre.setAuteur(auteur);
        Livre savedLivre = livreRepository.save(livre);

        log.info("Fin de la transaction : livre créé avec succès ");
        return livreMapper.livreDto(savedLivre);
    }

    @Override
    @Cacheable("livres")
    @Transactional(readOnly = true)
    public List<LivreResponse> getAllLivre() {
        log.info("Début de la transaction : récupération de tous les livres");
        log.info("Lecture depuis PostgreSQL");

        List<Livre> livres = livreRepository.findAll();

        log.info("Fin de la transaction tous les livres récupérés");
        return livreMapper.livreDtos(livres);
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable(value = "LivresById", key = "#id")
    public LivreResponse getLivreById(Long id) {
        log.info("Début de la transaction : recherche du livre avec ID = {}", id);
        log.info("Lecture depuis la base de donnée");

        Livre livre = livreRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Livre non trouvé avec ID : {}", id);
                    return new ResourceNotFoundException("Livre non trouvé avec ID : " + id);
                });

        log.info("Fin de la transaction : livre trouvé avec succès (ID = {})", id);
        return livreMapper.livreDto(livre);
    }

    @Override
    @CachePut(value = "LivresById", key = "#id")
    @Transactional
    public LivreResponse updateLivre(Long id, LivreRequest livreRequest) {
        log.info("Début de la transaction : mise à jour du livre avec ID = {}", id);

        Livre livre = livreRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Livre non trouvé pour mise à jour (ID = {})", id);
                    return new ResourceNotFoundException("Livre non trouvé avec ID : " + id);
                });

        // Vérification des champs obligatoires
        if (livreRequest.getTitre() == null || livreRequest.getIsbn() == null ||
                livreRequest.getNombrePages() == null || livreRequest.getAuteurId() == null) {
            log.error("Les champs obligatoires (titre, isbn, nombrePages, auteurId) doivent être remplis pour la mise à jour");
            throw new ResourceNotFoundException("Les champs titre, isbn, nombrePages et auteurId sont obligatoires");
        }

        Auteur auteur = auteurRepository.findById(livreRequest.getAuteurId())
                .orElseThrow(() -> {
                    log.error("Auteur non trouvé avec ID : {}", livreRequest.getAuteurId());
                    return new ResourceNotFoundException("Auteur non trouvé avec ID : " + livreRequest.getAuteurId());
                });

        if (livreRepository.existsByIsbn(livreRequest.getIsbn()) &&
                !livre.getIsbn().equals(livreRequest.getIsbn())) {
            log.error("Un autre livre avec cet ISBN existe déjà ({})", livreRequest.getIsbn());
            throw new DuplicateResourceException("Un livre avec cet ISBN existe déjà !");
        }

        livre.setTitre(livreRequest.getTitre());
        livre.setIsbn(livreRequest.getIsbn());
        livre.setNombrePages(livreRequest.getNombrePages());
        livre.setAuteur(auteur);

        Livre updatedLivre = livreRepository.save(livre);

        log.info("Fin de la transaction : livre mis à jour avec succès");
        return livreMapper.livreDto(updatedLivre);
    }

    @Override
    @CacheEvict(value = "LivresById", key = "#id")
    @Transactional
    public void deletelivre(Long id) {
        log.info("Début de la transaction : suppression du livre avec ID = {}", id);

        if (!livreRepository.existsById(id)) {
            log.error("Livre non trouvé pour suppression");
            throw new ResourceNotFoundException("Livre non trouvé avec ID : " + id);
        }

        livreRepository.deleteById(id);
        log.info("Fin de la transaction : livre supprimé avec succès");
    }
}
