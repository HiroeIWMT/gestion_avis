package fr.eni.gestionavis.bo;
import org.springframework.data.mongodb.core.mapping.Field;
import lombok.*;

//POJO
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Client {
    @Field(name = "login")
    private String pseudo;

    @Field(name = "quantity_ordered")
    private int quantiteCommandee;
}