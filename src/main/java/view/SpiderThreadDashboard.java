package view;
import controller.Main;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SpiderThreadDashboard extends Application {
    final private Main myController = new Main();

    public SpiderThreadDashboard() {}

    @Override
    public void start(Stage arg0) throws Exception {
        Label label = new Label("Enter a URI");
        label.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        TextField text = new TextField();
        text.setPromptText("Enter valid URI");
        text.setMaxWidth(200);
        text.setStyle("-fx-font-size: 14px;");

        Button crawlButton = new Button("Crawl");
        crawlButton.setStyle("-fx-font-size: 14px;");

        crawlButton.setOnAction(event -> {
            final String url = text.getText();
            myController.startCrawl(url);
        });
        
        VBox vbox = new VBox();
        vbox.setAlignment(Pos.CENTER);
        vbox.getChildren().addAll(label, text, crawlButton);
        vbox.setSpacing(10);

        arg0.setTitle("SpiderThread");
        arg0.setScene(new Scene(vbox, 500, 500));
        arg0.show();

    }

}