package Gestion_Bibliotheque.isi.sn.mapper;

import Gestion_Bibliotheque.isi.sn.dto.LivreRequest;
import Gestion_Bibliotheque.isi.sn.dto.LivreResponse;
import Gestion_Bibliotheque.isi.sn.entity.Livre;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LivreMapper {

    Livre entityLivre(LivreRequest livreRequest);

    @Mapping(target = "auteurId", source = "auteur.id")
    @Mapping(target = "prenomAuteur", source = "auteur.prenom")
    @Mapping(target = "nomAuteur", source = "auteur.nom")
    LivreResponse livreDto(Livre livre);

    List<LivreResponse> livreDtos(List<Livre> livres);


}
