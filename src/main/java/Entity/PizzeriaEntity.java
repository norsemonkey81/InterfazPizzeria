package Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class PizzeriaEntity {

    private String usuario;
    private String nomApe;
    private String correo;
    private String contra;
    private String tipo;
    private Double precios;

    private String nomPiz;
    private double precioPiz;
    private String descripcionPiz;
    private boolean activaPiz;
    private String imagenPizz;
}
