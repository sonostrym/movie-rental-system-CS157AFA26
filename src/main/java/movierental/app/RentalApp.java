package movierental.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class RentalApp extends Application {
    @Override 
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/movierental/app/login.fxml"));
        Scene home = new Scene(loader.load(), 1280, 720);
        stage.setTitle("Movie Rental System - Login");
        stage.setScene(home);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
