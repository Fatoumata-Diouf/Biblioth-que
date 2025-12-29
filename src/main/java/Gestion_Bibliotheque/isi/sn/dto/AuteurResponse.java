package Gestion_Bibliotheque.isi.sn.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuteurResponse implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String nom;
    private String prenom;
    private String email;
    private LocalDate dateNaissance;
}
