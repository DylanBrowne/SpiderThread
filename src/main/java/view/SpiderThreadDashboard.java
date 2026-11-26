package view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SpiderThreadDashboard extends Application {

    public SpiderThreadDashboard() {}

    @Override
    public void start(Stage arg0) throws Exception {
        Button crawlButton = new Button("Crawl");
        
        VBox vbox = new VBox();
        vbox.getChildren().add(crawlButton);
        vbox.setSpacing(10);

        arg0.setTitle("SpiderThread");
        arg0.setScene(new Scene(vbox));
        arg0.show();

    }

}