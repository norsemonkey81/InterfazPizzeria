package com.example.pizzeria;

import Entity.PizzeriaEntity;
import Model.PizzeriaDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;

import java.sql.SQLException;

public class PizzasAdminController {
    private PizzeriaDAO pizzeriaDAO;

    @FXML
    private TableView<PizzeriaEntity> tablaPizzas;

    @FXML
    private TableColumn<PizzeriaEntity, String> colNombre;
    @FXML
    private TableColumn<PizzeriaEntity, Double> colPrecio;
    @FXML
    private TableColumn<PizzeriaEntity, String> colDescripcion;
    @FXML
    private TableColumn<PizzeriaEntity, Boolean>colActiva;
    @FXML
    private TableColumn<PizzeriaEntity, Void> colAcciones;


    @FXML
    private void initialize() {
        pizzeriaDAO = new PizzeriaDAO();


        /*
        -celda -> ... es una función lambda. JavaFX
         le entrega una celda que contiene los datos de una fila.

        -new SimpleStringProperty(...) convierte ese String
         en una propiedad observable que JavaFX puede usar para mostrarlo en la tabla.
         */
        colNombre.setCellValueFactory(
                celda -> new javafx.beans.property.SimpleStringProperty(
                        celda.getValue().getNomPiz()));

        colPrecio.setCellValueFactory(
                celda -> new javafx.beans.property.SimpleObjectProperty<>(
                        celda.getValue().getPrecioPiz()));

        colDescripcion.setCellValueFactory(
                celda -> new javafx.beans.property.SimpleStringProperty(
                        celda.getValue().getDescripcionPiz()));

        colActiva.setCellValueFactory(
                celda -> new javafx.beans.property.SimpleBooleanProperty(
                        celda.getValue().isActivaPiz()));//Por que coño das error?


        configurarBotones();

        try {
            tablaPizzas.setItems(
                    FXCollections.observableArrayList(pizzeriaDAO.listarPizzas()));

            } catch (SQLException e) {
            e.printStackTrace();

        }
    }

    private void configurarBotones() {
        colAcciones.setCellFactory(columna -> new TableCell<>() {
            private final Button editar = new Button("Editar");
            private final Button borrar = new Button("Borrar");
            private final HBox botones = new HBox(5, editar, borrar);

            {
                editar.setOnAction(event -> {
                    PizzeriaEntity pizza = getTableView()
                            .getItems().get(getIndex());
                    // TODO: abrir la edición de esta pizza
                });

                borrar.setOnAction(event -> {
                    PizzeriaEntity pizza = getTableView()
                            .getItems().get(getIndex());
                    // TODO: borrar esta pizza
                });
            }

            @Override
            protected void updateItem(Void item, boolean vacio) {
                super.updateItem(item, vacio);
                setGraphic(vacio ? null : botones);
            }
        });
    }
}
