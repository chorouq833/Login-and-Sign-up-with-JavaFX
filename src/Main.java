import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Charger le fichier FXML depuis le dossier src
        Parent root = FXMLLoader.load(getClass().getResource("Main.fxml"));

        // Créer la scène
        Scene scene = new Scene(root);

        // Configurer la fenêtre
        primaryStage.setTitle("Login & Signup Interface");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
