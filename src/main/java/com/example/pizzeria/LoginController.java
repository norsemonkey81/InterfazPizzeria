package com.example.pizzeria;

import Entity.PizzeriaEntity;
import Model.PizzeriaDAO;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import Generales.Generales;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.SQLException;

public class LoginController {

    PizzeriaDAO pizzeriaDAO;

    @FXML
    private TextField txtUsr;
    @FXML
    private TextField txtContr;

    public void comprobarCredenciales(ActionEvent actionEvent) throws SQLException, IOException {

        pizzeriaDAO = new PizzeriaDAO();

        String usuario = txtUsr.getText();
        String contra = txtContr.getText();

        PizzeriaEntity credenciales = new PizzeriaEntity();
        credenciales.setUsuario(usuario);
        credenciales.setContra(contra);


        PizzeriaEntity pizz = pizzeriaDAO.comprobarCredenciales(credenciales);

        if (pizz != null) {
            System.out.println("Inicio de sesión correcto");
            if(pizz.getTipo().equals("Admin")) {
                Generales.cambiarVentana(actionEvent, "menu-admin.fxml", "Inicio", pizz);
                System.out.println(pizz.getTipo());
            }else{
                Generales.cambiarVentana(actionEvent, "menu-usuario.fxml", "Inicio", pizz);
            }
        } else {
            System.out.println("Usuario o contraseña incorrectos");

        }
    }

    public void registrar(ActionEvent actionEvent) throws IOException {
        Generales.cambiarVentana(actionEvent, "Registro.fxml", "Registro");

    }

}
