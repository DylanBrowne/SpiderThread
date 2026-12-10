
package view;

import controller.Main;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class SpiderThreadDashboard extends Application {

    private final Main myController = new Main();

    @Override
    public void start(Stage theStage) {

        Label title = new Label("SpiderThread");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        Label urlLabel = new Label("Enter a URI");

        TextField urlInput = new TextField();
        urlInput.setPromptText("Enter valid URI");
        urlInput.setMaxWidth(300);

        Button crawlButton = new Button("Crawl");
        crawlButton.setMinSize(120, 40);
        crawlButton.setPrefSize(120, 40);
        crawlButton.setMaxSize(120, 40);
        crawlButton.setPadding(Insets.EMPTY); // remove default padding for exact sizing
        crawlButton.setFont(new Font(15));

        Label currentUrlLabel = new Label("Current URL: None");
        Label processedCountLabel = new Label("Processed: 0");
        Label queuedCountLabel = new Label("Queued: 0");

        Label processedLabel = new Label("Processed URLs");
        Label queuedLabel = new Label("Queued URLs");

        ObservableList<String> processedItems =
                FXCollections.observableArrayList();

        ObservableList<String> queuedItems =
                FXCollections.observableArrayList();

        ListView<String> processedList = new ListView<>(processedItems);
        ListView<String> queuedList = new ListView<>(queuedItems);

        HBox lists = new HBox(15);
        lists.setAlignment(Pos.CENTER);

        VBox processedBox = new VBox(5, processedLabel, processedList);
        VBox queuedBox = new VBox(5, queuedLabel, queuedList);
        processedBox.setAlignment(Pos.CENTER);
        queuedBox.setAlignment(Pos.CENTER);

        processedBox.setPrefWidth(220);
        queuedBox.setPrefWidth(220);

        lists.getChildren().addAll(processedBox, queuedBox);

        crawlButton.setOnAction(event -> {

            final String url = urlInput.getText().trim();

            if (url.isEmpty()) {
                currentUrlLabel.setText("Please enter a URL.");
                return;
            }

            // Clear previous crawl results.
            processedItems.clear();
            queuedItems.clear();

            processedCountLabel.setText("Processed: 0");
            queuedCountLabel.setText("Queued: 0");
            currentUrlLabel.setText("Starting crawl...");

            crawlButton.setDisable(true);

            Task<Void> crawlTask = new Task<>() {

                @Override
                protected Void call() {

                    myController.startCrawl(url, progress -> {

                        Platform.runLater(() -> {

                            processedItems.setAll(
                                    progress.visitedUrls());

                            queuedItems.setAll(
                                    progress.queuedUrls());

                            processedCountLabel.setText(
                                    "Processed: "
                                    + progress.getProcessedCount());

                            queuedCountLabel.setText(
                                    "Queued: "
                                    + progress.getQueuedCount());

                            if (progress.currentUrl() != null) {
                                currentUrlLabel.setText(
                                        "Crawling: "
                                        + progress.currentUrl());
                            }
                        });
                    });

                    return null;
                }
            };

            crawlTask.setOnSucceeded(event1 -> {
                currentUrlLabel.setText("Crawling completed.");
                crawlButton.setDisable(false);
            });

            crawlTask.setOnFailed(event2 -> {
                currentUrlLabel.setText(
                        "Crawl failed: "
                        + crawlTask.getException().getMessage());

                crawlButton.setDisable(false);
            });

            Thread crawlThread = new Thread(crawlTask);
            crawlThread.setDaemon(true);
            crawlThread.start();
        });

        VBox root = new VBox(
                12,
                title,
                urlLabel,
                urlInput,
                crawlButton,
                currentUrlLabel,
                processedCountLabel,
                queuedCountLabel,
                lists
        );

        root.setAlignment(Pos.CENTER);
        root.setSpacing(12);
        root.setStyle("-fx-padding: 20px;");

        theStage.setTitle("SpiderThread");
        theStage.setScene(new Scene(root, 650, 550));
        theStage.show();
    }
}
