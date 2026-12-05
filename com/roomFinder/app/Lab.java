package roomFinder.app;

import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Lab extends Room {
    public Lab(String block, String roomNumber){
        super(block, roomNumber);
    }

    @Override
    public void display(Stage stage){
        Label txt = new Label("Lab " + getBlock() + "-" + getRoomNumber());
        StackPane root = new StackPane(txt);
        root.setStyle("-fx-background-color: #FFFFFF;");
        stage.setTitle("COMSATS Room Finder");
        stage.getScene().setRoot(root);
        stage.show();
    }
}
