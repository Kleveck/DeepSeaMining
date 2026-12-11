package pt.isec.pa.deepsea.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import pt.isec.pa.deepsea.model.DeepSeaManager;

public class MainJFX extends Application {

    private DeepSeaManager manager;

    @Override
    public void init() {
        manager = new DeepSeaManager();
    }

    @Override
    public void start(Stage stage) {
        LogStage logStage = new LogStage(manager);
        logStage.initOwner(stage);  // janela de logs fica associada à janela principal

        RootPane root = new RootPane(manager, stage, logStage);
        Scene scene = new Scene(root, 800, 700);
        stage.setScene(scene);
        stage.setTitle("Deep Sea Mining");
        stage.show();
    }
}