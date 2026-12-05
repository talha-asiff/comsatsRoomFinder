package roomFinder.app;

import javafx.application.Application;
import javafx.geometry.Pos;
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
import java.util.ArrayList;

public class MainApp extends Application {
    ArrayList<Room> rooms;
    public static void addNewRoom(Stage stage){
        Label txt = new Label("Add Room Info");
        TextField num = new TextField();
        TextField block = new TextField();
        num.setPromptText("Room no.");
        block.setPromptText("Block/Dept");
        Button btn1 = new Button("Add Room");
        Button btn2 = new Button("Cancel");
        HBox h = new HBox(btn1, btn2);
        btn2.setOnAction(e -> {
            home(stage);
        });
        VBox v = new VBox(txt, num, block, h);
        StackPane root = new StackPane(v);
        root.setStyle("-fx-background-color: #FFFFFF;");
        Scene scene = new Scene(root, 1080, 500);
        stage.setTitle("COMSATS Room Finder - Adding new Room");
        stage.setScene(scene);
        stage.show();
    }

    static void home(Stage stage){
        String uri = Path.of("com", "roomFinder", "app", "logo.png").toUri().toString();
        Image logo = new Image(uri);
        ImageView imageView = new ImageView(logo);
        imageView.setFitWidth(250);
        imageView.setPreserveRatio(true);
        Label label = new Label("        Find Room ");
        TextField field = new TextField();
        Button btn = new Button(" FIND ");
        btn.setOnAction(e -> {
            //Button working here
            // Room r = new Room();
            // r.display(stage);
            //___________
        });
        field.setPromptText("Room Number");
        HBox searchBar = new HBox(field, btn);
        searchBar.setAlignment(Pos.CENTER);
        Button addRoom = new Button("               Add New Room               ");
        addRoom.setOnAction(e -> {
            addNewRoom(stage);
        });
        addRoom.setStyle("-fx-background-color : #0040ff; -fx-text-fill: #FFFFFF;");
        Button searchSection = new Button("               Class TimeTable               ");
        VBox ver = new VBox(2, imageView, label, searchBar, addRoom, searchSection);
        ver.setAlignment(Pos.TOP_CENTER);
        ver.setStyle("-fx-background-color : #C9C9C9");
        HBox hor = new HBox(ver);
        StackPane root = new StackPane(hor);
        root.setStyle("-fx-background-color: #FFFFFF;");
        Scene scene = new Scene(root, 1080, 500);
        stage.setTitle("COMSATS Room Finder");
        stage.setScene(scene);
        stage.show();
    }
    @Override
    public void start(Stage stage) {
        home(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}