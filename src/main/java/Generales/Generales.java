package Generales;

import Entity.PizzeriaEntity;
import com.example.pizzeria.MenuAdminController;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class Generales {

    public static void cambiarVentana(
            ActionEvent actionEvent,
            String archivo,
            String titulo
    ) throws IOException {
        cambiarVentana(actionEvent, archivo, titulo, null);
    }

    public static void cambiarVentana(
            ActionEvent actionEvent,
            String archivo,
            String titulo,
            PizzeriaEntity usuario
    ) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                Generales.class.getResource(
                        "/com/example/pizzeria/" + archivo
                )
        );

        Parent root = fxmlLoader.load();

        // Al cargar menu-admin.fxml, su controlador recibe el usuario.
        if (usuario != null
                && fxmlLoader.getController() instanceof MenuAdminController controller) {
            controller.setUsuarioActual(usuario);
        }

        Scene scene = new Scene(root);

        Stage stage = (Stage) ((Node) actionEvent.getSource())
                .getScene()
                .getWindow();

        stage.setTitle(titulo);
        stage.setScene(scene);
        stage.sizeToScene();
        stage.show();
    }

    public static void mostrarDrawer(VBox drawer) {
        boolean mostrar = !drawer.isVisible();
        drawer.setVisible(mostrar);
    }
}