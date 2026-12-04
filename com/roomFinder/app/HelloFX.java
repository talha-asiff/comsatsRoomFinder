package roomFinder.app;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import java.nio.file.Path;

public class HelloFX extends Application {
    @Override
    public void start(Stage stage) {
        String uri = Path.of("com", "roomFinder", "app", "logo.png").toUri().toString();
        Image logo = new Image(uri);
        ImageView imageView = new ImageView(logo);
        imageView.setFitWidth(250);
        imageView.setPreserveRatio(true);
        Label label = new Label("Find Room ");
        TextField field = new TextField();
        Button btn = new Button("Room Number");
        btn.setOnAction(e -> {
            //Button working here

            //___________
        });
        field.setPromptText("Room Number");
        VBox ver = new VBox(2, imageView, label, field, btn);
        ver.setStyle("-fx-background-color : #C9C9C9");
        HBox hor = new HBox(ver);
        StackPane root = new StackPane(hor);
        root.setStyle("-fx-background-color: #FFFFFF;");
        Scene scene = new Scene(root, 1080, 500);
        stage.setTitle("Hello JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}