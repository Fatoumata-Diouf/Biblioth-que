package Gestion_Bibliotheque.isi.sn.service;


import Gestion_Bibliotheque.isi.sn.dto.LivreRequest;
import Gestion_Bibliotheque.isi.sn.dto.LivreResponse;

import java.util.List;

public interface LivreInterface {

    LivreResponse createLivre(LivreRequest livreRequest);

    List<LivreResponse> getAllLivre();

    LivreResponse getLivreById(Long id);

    LivreResponse updateLivre(Long id, LivreRequest livreRequest);

    void deletelivre(Long id);
}
