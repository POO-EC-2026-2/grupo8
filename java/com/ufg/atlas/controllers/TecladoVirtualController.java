package com.ufg.atlas.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class TecladoVirtualController {

    @FXML
    private TextField campoTexto;

    private TextField campoDestino;
    private boolean confirmado = false;


    public void definirCampoDestino(TextField campoDestino) {
        this.campoDestino = campoDestino;
        campoTexto.setText(campoDestino.getText());
    }


    public boolean foiConfirmado() {
        return confirmado;
    }


    @FXML
    private void digitarTecla(ActionEvent evento) {
        Button tecla = (Button) evento.getSource();
        campoTexto.appendText(tecla.getText());
    }


    @FXML
    private void digitarEspaco() {
        campoTexto.appendText(" ");
    }


    @FXML
    private void apagarUltimo() {
        String texto = campoTexto.getText();
        if (texto != null && !texto.isEmpty()) {
            campoTexto.setText(texto.substring(0, texto.length() - 1));
        }
    }

    @FXML
    private void limparTexto() {
        campoTexto.clear();
    }


    @FXML
    private void confirmar() {
        if (campoDestino != null) {
            campoDestino.setText(campoTexto.getText());
        }
        confirmado = true;
        fecharJanela();
    }


    @FXML
    private void cancelar() {
        fecharJanela();
    }


    private void fecharJanela() {
        ((Stage) campoTexto.getScene().getWindow()).close();
    }
}
