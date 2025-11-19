package com.hospital.pacemaker;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Main application class for the Pacemaker Configurator
 * This is the entry point for the JavaFX application
 */
public class PacemakerApp extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        // 加载主界面
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/MainView.fxml"));
        Parent root = loader.load();
        
        primaryStage.setTitle("心脏起搏器数据读取设置系统");
        primaryStage.setScene(new Scene(root, 800, 600));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}