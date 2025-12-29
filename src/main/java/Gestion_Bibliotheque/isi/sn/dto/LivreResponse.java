package Gestion_Bibliotheque.isi.sn.dto;


import Gestion_Bibliotheque.isi.sn.entity.Auteur;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LivreResponse implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String titre;
    private String isbn;
    private Integer nombrePages;
    private Long auteurId;
    private String prenomAuteur;
    private String nomAuteur;
}
