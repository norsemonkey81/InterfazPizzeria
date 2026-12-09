package com.example.pizzeria;

import Entity.PizzeriaEntity;
import Generales.Generales;
import Model.PizzeriaDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class MenuAdminController {
     PizzeriaDAO pizzeriaDAO;
     PizzeriaEntity usuarioActual;

    @FXML
    private VBox drawer;
    @FXML
    private StackPane contenedorBase;
    @FXML
    Button btInicio, btPizzas, btClientes, btTopClientes, btPedidos, btVolver;


    public void setUsuarioActual(PizzeriaEntity usuario) {
        this.usuarioActual = usuario;
        cargarVista("/com/example/pizzeria/inicio-admin.fxml");
    }

    @FXML
    private void initialize(){
        pizzeriaDAO = new PizzeriaDAO();
        cargarVista("/com/example/pizzeria/inicio-admin.fxml");

    }

    public void mostrarDrawer() {

        Generales.mostrarDrawer(drawer);
    }

    private void cargarVista(String archivo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(archivo));
            Parent vista = loader.load();


            if (loader.getController() instanceof InicioAdminController controller) {
                controller.setUsuarioActual(usuarioActual);
            }
            contenedorBase.getChildren().clear();

            contenedorBase.getChildren().add(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @FXML
    private void mostrarPizzas() {

        cargarVista("/com/example/pizzeria/pizzas-admin.fxml");

    }

    @FXML
    private void mostrarInicio() {

        cargarVista("/com/example/pizzeria/inicio-admin.fxml");

    }


    public void regresar(ActionEvent actionEvent) throws IOException {
        Generales.cambiarVentana(actionEvent, "Login.fxml", "login");
    }

}
