package com.example.subflowconfigadm.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MenuController {

    public void sair(){
        System.exit(0);
    }

    public void abrirMenuTesteApiBanco(ActionEvent event) throws Exception{
        FXMLLoader loaderTeste = new FXMLLoader(getClass().getResource("/com/example/subflowconfigadm/testeapibanco-view.fxml"));
        Scene sceneTeste = new Scene(loaderTeste.load()); //Scene passe o loader
        Stage stageTeste = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stageTeste.setScene(sceneTeste);
    }

    public void configuracaoAdministrador(ActionEvent event) throws Exception{
        FXMLLoader loaderAdm = new FXMLLoader(getClass().getResource("/com/example/subflowconfigadm/configuracaoadm-view.fxml"));
        Scene sceneConfigAdm = new Scene(loaderAdm.load());
        Stage stageConfigAdm = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stageConfigAdm.setScene(sceneConfigAdm);
    }
}
