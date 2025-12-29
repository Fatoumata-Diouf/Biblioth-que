package Gestion_Bibliotheque.isi.sn.service;

import Gestion_Bibliotheque.isi.sn.dto.AuteurRequest;
import Gestion_Bibliotheque.isi.sn.dto.AuteurResponse;
import Gestion_Bibliotheque.isi.sn.dto.LivreResponse;
import Gestion_Bibliotheque.isi.sn.entity.Auteur;
import Gestion_Bibliotheque.isi.sn.entity.Livre;
import Gestion_Bibliotheque.isi.sn.exceptions.DuplicateResourceException;
import Gestion_Bibliotheque.isi.sn.exceptions.ResourceNotFoundException;
import Gestion_Bibliotheque.isi.sn.mapper.AuteurMapper;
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
public class AuteurServiceImplementation implements AuteurInterface {

    private final AuteurRepository auteurRepository;
    private final LivreRepository livreRepository;
    private final AuteurMapper auteurMapper;
    private final LivreMapper livreMapper;


    @Override
    @Transactional
    @CacheEvict(value = "Auteurs", allEntries = true)
    public AuteurResponse createAuteur(AuteurRequest auteurRequest) {
        log.info("Début de la transaction : création d’un auteur");

        if (auteurRequest.getNom() == null || auteurRequest.getPrenom() == null || auteurRequest.getEmail() == null || auteurRequest.getDateNaissance() == null) {
            log.error("Les champs obligatoires (nom, prénom, email, dateNaissance) doivent être remplis");
            throw new ResourceNotFoundException("Les champs nom, prénom, email et dateNaissance sont obligatoires");
        }

        if (auteurRepository.existsByEmail(auteurRequest.getEmail())) {
            log.error("Échec de la création : un auteur avec cet email existe déjà");
            throw new DuplicateResourceException("Un auteur avec cet email existe déjà !");
        }

        Auteur auteur = auteurMapper.entityAuteur(auteurRequest);
        Auteur savedAuteur = auteurRepository.save(auteur);

        log.info("Fin de la transaction : auteur créé avec succès");
        return auteurMapper.auteurDto(savedAuteur);
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable("Auteurs")
    public List<AuteurResponse> getAllAuteur() {
        log.info("Début de la transaction : récupération de tous les auteurs");
        log.info("Lecture depuis PostgreSQL (pas le cache)");

        List<Auteur> auteurs = auteurRepository.findAll();
        log.info("Fin de la transaction liste des auteurs récupérés");

        return auteurMapper.auteurListe(auteurs);
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable(value = "AuteursById", key = "#id")
    public AuteurResponse getAuteurById(Long id) {
        log.info("Début de la transaction : recherche de l’auteur avec ID = {}", id);
        log.info("Lecture depuis la base de donnée");
        Auteur auteur = auteurRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Auteur non trouvé avec l’ID : {}", id);
                    return new ResourceNotFoundException("Auteur non trouvé avec l'id : " + id);
                });

        log.info("Fin de la transaction : auteur trouvé avec succès (ID = {})", id);
        return auteurMapper.auteurDto(auteur);
    }

    @Override
    @CachePut(value = "AuteursById", key = "#id")
    @Transactional
    public AuteurResponse updateAuteur(Long id, AuteurRequest auteurRequest) {
        log.info("Début de la transaction : mise à jour de l’auteur ");

        Auteur auteur = auteurRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Auteur non trouvé pour la mise à jour");
                    return new ResourceNotFoundException("Auteur non trouvé avec l'id : " + id);
                });

        if (auteurRequest.getNom() == null || auteurRequest.getPrenom() == null || auteurRequest.getEmail() == null || auteurRequest.getDateNaissance() == null) {
            log.error("Les champs obligatoires (nom, prénom, email, dateNaissance) doivent être remplis pour la mise à jour");
            throw new ResourceNotFoundException("Les champs nom, prénom, email et dateNaissance sont obligatoires");
        }

        auteur.setNom(auteurRequest.getNom());
        auteur.setPrenom(auteurRequest.getPrenom());
        auteur.setEmail(auteurRequest.getEmail());
        auteur.setDateNaissance(auteurRequest.getDateNaissance());

        Auteur updatedAuteur = auteurRepository.save(auteur);

        log.info("Fin de la transaction : auteur mis à jour avec succès");
        return auteurMapper.auteurDto(updatedAuteur);
    }

    @Override
    @CacheEvict(value = "AuteursById", key = "#id")
    @Transactional
    public void deleteAuteur(Long id) {
        log.info("Début de la transaction : suppression de l’auteur");

        Auteur auteur = auteurRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Auteur non trouvé pour la suppression ");
                    return new ResourceNotFoundException("Auteur non trouvé avec l'id : " + id);
                });

        livreRepository.deleteAllByAuteurId(auteur.getId());
        auteurRepository.delete(auteur);

        log.info("Fin de la transaction : auteur supprimé avec succès");
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable(value = "auteurLivres", key = "#auteurId")
    public List<LivreResponse> getBooksByAuthor(Long auteurId) {
        log.info("Début de la transaction : récupération des livres");
        log.info("Lecture depuis PostgreSQL");
        List<Livre> livres = livreRepository.findByAuteurId(auteurId);

        log.info("Fin de la transaction ");
        return livreMapper.livreDtos(livres);
    }
}
