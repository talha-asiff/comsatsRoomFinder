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

public abstract class Room {
    private String block;
    private String roomNumber;
    private String[] sections = new String[12];

    public Room(String block, String roomNumber){
        this.block = block;
        this.roomNumber = roomNumber;
        for(int i = 0; i < 12; i++){
            sections[i] = "FREE";
        }
    }

    public void putSection(int index, String s){
        sections[index] = s;
    }

    public String getBlock(){
        return block;
    }

    public String getRoomNumber(){
        return roomNumber;
    }

    public String getSection(int index){
        return sections[index];
    }

    public void display(Stage stage){
        Label txt = new Label("Hello world");
        StackPane root = new StackPane(txt);
        root.setStyle("-fx-background-color: #FFFFFF;");
        Scene scene = new Scene(root, 1080, 500);
        stage.setTitle("COMSATS Room Finder");
        stage.setScene(scene);
        stage.show();
    }

    public void printTimeSlots(){
        for(String s : sections){
            System.out.println(s);
        }
    }

    public String currentSlotPrint(int index){
        return "                      " + roomNumber + "                                 " + block + "                             " + sections[index] + "  \n";
    }
}
