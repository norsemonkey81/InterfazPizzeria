module com.example.pizzeria {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires static lombok;
    //requires com.mysql.cj;


    opens com.example.pizzeria to javafx.fxml;
    exports com.example.pizzeria;
}