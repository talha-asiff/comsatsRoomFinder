package roomFinder.app;

import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Classroom extends Room {
    public Classroom(String block, String roomNumber){
        super(block, roomNumber);
    }

    @Override
    public void display(Stage stage){
        Label txt = new Label("Classroom " + getBlock() + "-" + getRoomNumber());
        StackPane root = new StackPane(txt);
        root.setStyle("-fx-background-color: #FFFFFF;");
        stage.setTitle("COMSATS Room Finder");
        stage.getScene().setRoot(root);
        stage.show();
    }
}
