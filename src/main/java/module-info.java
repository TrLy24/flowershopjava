module com.example.flowershopapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires de.jensd.fx.glyphs.fontawesome;
    requires java.sql;
    requires mysql.connector.java;
    requires jbcrypt;
    requires layout;
    requires kernel;
    requires java.desktop;
    requires io;


    opens com.example.flowershopapp to javafx.fxml;
    exports com.example.flowershopapp;
}