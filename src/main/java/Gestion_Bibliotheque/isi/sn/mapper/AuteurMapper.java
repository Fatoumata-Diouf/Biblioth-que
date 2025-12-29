package Gestion_Bibliotheque.isi.sn.mapper;

import Gestion_Bibliotheque.isi.sn.dto.AuteurRequest;
import Gestion_Bibliotheque.isi.sn.dto.AuteurResponse;
import Gestion_Bibliotheque.isi.sn.entity.Auteur;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AuteurMapper {

    Auteur entityAuteur(AuteurRequest auteurRequest);
    AuteurResponse auteurDto(Auteur auteur);
    List<AuteurResponse> auteurListe(List<Auteur> auteurs);
}
