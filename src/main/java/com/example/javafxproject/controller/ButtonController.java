package com.example.javafxproject.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;

public class ButtonController {
    @FXML
    Button buttonSair;

    @FXML public void warning(){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("");
        alert.setHeaderText("Voce esta saindo do programa");
        alert.setContentText("Voce realmente deseja sair?");
    }
}
