package com.example.pizzeria;

import Entity.PizzeriaEntity;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class InicioAdminController {

    PizzeriaEntity usuarioActual;

    @FXML
    private Label txtInicio;


    public void setUsuarioActual(PizzeriaEntity usuario) {

        this.usuarioActual = usuario;

        if (usuario != null) {
            txtInicio.setText("Bienvenido " + usuario.getUsuario());
        }
    }


}
