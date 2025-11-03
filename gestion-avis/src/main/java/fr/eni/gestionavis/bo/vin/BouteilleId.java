package fr.eni.gestionavis.bo.vin;
import java.io.Serializable;
import org.springframework.data.mongodb.core.mapping.Field;
import lombok.*;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@ToString
@Builder
public class BouteilleId implements Serializable{
    private static final long serialVersionUID = 1L;
    @Field(name = "bottle_id")
    private int idBouteille;
    @Field(name = "region_id")
    private int idRegion;
    @Field(name = "color_id")
    private int idCouleur;
}