package com.example.pizzeria;

import Entity.PizzeriaEntity;
import Model.PizzeriaDAO;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class CartaControllerService implements Initializable {

    @FXML
    private VBox contenedorFilas;

    private final PizzeriaDAO dao = new PizzeriaDAO();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        cargarPizzas();
    }

    private void cargarPizzas() {
        try {
            List<PizzeriaEntity> pizzas = dao.listarPizzasCarta();
            HBox fila = null;
            int tarjetasEnFila = 0;

            for (PizzeriaEntity pizza : pizzas) {
                // Solo crea una fila cuando hace falta.
                if (fila == null || tarjetasEnFila == 3) {
                    fila = new HBox(15);
                    fila.setAlignment(Pos.TOP_LEFT);
                    fila.setPadding(new Insets(10));
                    contenedorFilas.getChildren().add(fila);
                    tarjetasEnFila = 0;
                }

                fila.getChildren().add(crearTarjeta(pizza));
                tarjetasEnFila++;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            // AQUI mostrar un mensaje de error en la interfaz.
        }
    }

    private VBox crearTarjeta(PizzeriaEntity pizza) {
        ImageView imagen = new ImageView();
        imagen.setFitWidth(180);
        imagen.setFitHeight(130);
        imagen.setPreserveRatio(true);

        // Esto presupone que imagenPizz contiene una ruta o URL válida.
        //NOTA : no la contiene, no he puesto imagenes (Aún).
        String rutaImagen = pizza.getImagenPizz();
        if (rutaImagen != null && !rutaImagen.isBlank()) {
            try {
                imagen.setImage(new Image(rutaImagen, true));
            } catch (IllegalArgumentException e) {
                System.err.println("No se pudo cargar la imagen: " + rutaImagen);
            }
        }

        Label nombre = new Label(pizza.getNomPiz());
        nombre.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        Label descripcion = new Label(pizza.getDescripcionPiz());
        descripcion.setWrapText(true);

        Button comprar = new Button("Comprar");
        comprar.getStyleClass().add("boton-comprar");

        comprar.setOnAction(event -> {
            // "pizza" es la pizza asociada a esta tarjeta.
            System.out.println("Comprar");

            // Aquí puedes llamar al metodo que añada la pizza al pedido
        });

        Label precio = new Label(String.format("%.2f €", pizza.getPrecioPiz()));

        VBox tarjeta = new VBox(10, imagen, nombre, precio, descripcion, comprar);
        tarjeta.setAlignment(Pos.TOP_CENTER);
        tarjeta.setPadding(new Insets(10));
        tarjeta.setPrefWidth(200);
        tarjeta.getStyleClass().add("vboxOpcion");
        return tarjeta;
    }
}