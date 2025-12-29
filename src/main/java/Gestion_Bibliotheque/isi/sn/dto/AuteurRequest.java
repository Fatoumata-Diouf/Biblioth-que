package Gestion_Bibliotheque.isi.sn.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuteurRequest {

    @NotNull(message = "Le champ nom est obliqatoire")
    private String nom;

    @NotNull(message = "Le champ prenom est obliqatoire")
    private String prenom;

    @NotNull(message = "Le champ email est obliqatoire")
    private String email;

    @NotNull(message = "Le champ dateNaissance est obliqatoire")
    private LocalDate dateNaissance;
}
