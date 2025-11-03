package fr.eni.gestionavis.bo;
import java.time.LocalDateTime;

import fr.eni.gestionavis.bo.vin.Bouteille;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.*;
import lombok.*;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "reviews")
public class Avis {
    @Id
    private String id;

    private int note;

    @Field(name = "commentary")
    private String commentaire;

    private LocalDateTime date;

    //assocttiation
    private Client client;

    @DBRef
    @Field("bottele_id")
    private Bouteille bouteille;
}