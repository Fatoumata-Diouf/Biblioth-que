package Gestion_Bibliotheque.isi.sn.service;


import Gestion_Bibliotheque.isi.sn.dto.AuteurRequest;
import Gestion_Bibliotheque.isi.sn.dto.AuteurResponse;
import Gestion_Bibliotheque.isi.sn.dto.LivreResponse;

import java.util.List;

public interface AuteurInterface {

    AuteurResponse createAuteur(AuteurRequest auteurRequest);

    List<AuteurResponse> getAllAuteur();

    AuteurResponse getAuteurById(Long id);

    AuteurResponse updateAuteur(Long id, AuteurRequest auteurRequest);

    void deleteAuteur(Long id);

    List<LivreResponse> getBooksByAuthor(Long auteurId);
}
