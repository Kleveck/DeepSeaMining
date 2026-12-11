package pt.isec.pa.deepsea.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import pt.isec.pa.deepsea.model.DeepSeaManager;
import pt.isec.pa.deepsea.ui.canvas.SeaBedCanvas;

public class SeaBedTestApp extends Application {

    @Override
    public void start(Stage stage) {

        DeepSeaManager manager = new DeepSeaManager();

        SeaBedCanvas canvas = new SeaBedCanvas(manager);

        Scene scene = new Scene(canvas.getParent(), 800, 800);

        stage.setScene(scene);
        stage.setTitle("SeaBed Test");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}