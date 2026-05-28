package de.whs.mci.hellofxml;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private final String VIEW = "meinview.fxml";

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(App.class.getResource(VIEW));
        Parent root = loader.load();
        Scene scene = new Scene(root , 1000 , 850);
        stage.setScene(scene);
        stage.setTitle("Weinbestellung");
        stage.setMinWidth(680);
            stage.setMaxHeight(650);

        stage.show();
    }
//    private final String VIEW = "meinview.fxml";
//
//    @Override
//    public void start(Stage stage) throws IOException {
//        FXMLLoader loader = new FXMLLoader(App.class.getResource(VIEW));
//        Parent root = loader.load();
//        Scene scene = new Scene(root);
//        stage.setScene(scene);
//        stage.setTitle("Weinbestellung erfassen - Weinhandel");
//        stage.setMinWidth(680);
//        stage.setMinHeight(650);
//        stage.show();





    public static void main(String[] args) {
        launch();
    }

}