package Gestion_Bibliotheque.isi.sn.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LivreRequest {

    @NotNull(message = "Le champ titre est obliqatoire")
    private String titre;

    @NotNull(message = "Le champ ISBN est obliqatoire")
    private String isbn;

    @NotNull(message = "Le champ nombrePages est obliqatoire")
    @Min(value = 1, message = "Le nombre de pages doit etre superieur à 0")
    private Integer nombrePages;

    @NotNull(message = "L'identifiant de l'auteur est obligatoire")
    private Long auteurId;
}
