package com.example;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class AlertView {
    public void showWarning(){
        Alert alert = new Alert(AlertType.WARNING);
        alert.setContentText("ジャンルと本の長さを選択してください。");
        alert.showAndWait();
    }
}
