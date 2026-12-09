package com.example.pizzeria;

import Entity.PizzeriaEntity;
import Model.PizzeriaDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class PizzasAdminController<Pizzas> {
    PizzeriaDAO pizzeriaDAO;

    @FXML
    private TableView<Pizzas> tablaPizzas;

    @FXML
    private TableColumn<Pizzas, String> colNombre;
    @FXML
    private TableColumn<Pizzas, Double> colPrecio;
    @FXML
    private TableColumn<Pizzas, Integer> colStock;
    @FXML
    private TableColumn<Pizzas, Void> colAcciones;

    @FXML
    private void initalize(PizzeriaEntity pizz){

        pizzeriaDAO = new PizzeriaDAO;
        this.totPizzas = totPizza;

        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colAcciones.setCellValueFactory(new PropertyValueFactory<>("acciones"));

        tablaPizzas.setItems();

        tablaPizzas.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS
        );
    }



}
