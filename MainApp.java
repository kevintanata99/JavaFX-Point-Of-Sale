import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Login login = new Login();
        Scene scene = new Scene(login.getRoot(), 400, 300);
        primaryStage.setTitle("Point of Sale - Login");
        primaryStage.setScene(scene);

        login.setOnLoginSuccess(() -> {
            PointOfSale pos = new PointOfSale();
            Scene posScene = new Scene(pos.getRoot(), 1000, 600);
            posScene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());
            primaryStage.setScene(posScene);
            primaryStage.setTitle("Point of Sale - Main Menu");
        });

        primaryStage.show();
    }
}