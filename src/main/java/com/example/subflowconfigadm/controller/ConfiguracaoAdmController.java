package com.example.subflowconfigadm.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ConfiguracaoAdmController {

    public void voltar (ActionEvent event) throws Exception{
        FXMLLoader loaderTeste = new FXMLLoader(getClass().getResource("/com/example/subflowconfigadm/menu-view.fxml"));
        Scene sceneTeste = new Scene(loaderTeste.load()); //Scene passe o loader
        Stage stageTeste = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stageTeste.setScene(sceneTeste);
    }
}
