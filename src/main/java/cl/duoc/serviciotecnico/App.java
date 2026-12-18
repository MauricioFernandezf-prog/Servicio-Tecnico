package cl.duoc.serviciotecnico;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(
                App.class.getResource("/cl/duoc/serviciotecnico/view/main-view.fxml")
        );
        Scene scene = new Scene(fxmlLoader.load(), 1280, 760);
        stage.setTitle("Servicio Técnico - Gestión de Órdenes");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
