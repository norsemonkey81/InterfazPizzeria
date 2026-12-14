package com.example.pizzeria;

import Entity.PizzeriaEntity;
import Model.PizzeriaDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.sql.SQLException;

public class InicioAdminController {
    PizzeriaDAO pizzeriaDAO;

    PizzeriaEntity usuarioActual;

    @FXML
    private Label txtInicio;
    @FXML
    private Label cantPizzas;
    @FXML
    private Label cantClientes;
    @FXML
    private Label cantPedidos;
    @FXML
    private Label dineroDisp;


    @FXML
    private void initialize() {
        pizzeriaDAO = new PizzeriaDAO();
        try {
            int cantidadPiz = pizzeriaDAO.obtenerNumPizzas();
            cantPizzas.setText(String.valueOf(cantidadPiz));
            int cantidadCli = pizzeriaDAO.obtenerNumClientes();
            cantClientes.setText(String.valueOf(cantidadCli));
        } catch (SQLException e) {
            e.printStackTrace();
            if(cantPizzas==null) {
                cantPizzas.setText("Error");
            }else if (cantClientes==null){
                cantClientes.setText("Error");
            }
        }

    }


    public void setUsuarioActual(PizzeriaEntity usuario) {

        this.usuarioActual = usuario;

        if (usuario != null) {
            txtInicio.setText("Bienvenido " + usuario.getUsuario());
        }
    }



}
