package roomFinder.app;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import java.nio.file.Path;
import java.util.ArrayList;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import javafx.scene.control.ScrollPane;

public class MainApp extends Application {
    static ArrayList<Room> rooms = new ArrayList<>();
    private static Timeline clockTimeline;
    private static Timeline clockTimeline2;
    public static void addNewRoom(Stage stage){
        Label txt = new Label("Add Room Info");
        TextField num = new TextField();
        TextField block = new TextField();
        CheckBox isLab = new CheckBox("Is lab? ");
        num.setPromptText("Room no.");
        block.setPromptText("Block/Dept");
        Button btn1 = new Button("Add Room");
        Button btn2 = new Button("Cancel");
        HBox h = new HBox(isLab,btn1, btn2);
        Label errMsg = new Label();
        btn1.setOnAction(e -> {
            if(num.getText().isEmpty() == false){
                if(isLab.isSelected()){
                Room room = new Lab(block.getText(), num.getText());
                rooms.add(room);
                setTime(stage, room);
                
            } else {
                Room room = new Lab(block.getText(), num.getText());
                rooms.add(room);
                setTime(stage, room);
            }
            } else {
                errMsg.setText("Required fields");
                errMsg.setStyle("-fx-text-fill: #ff0000;");
            }
        });
        btn2.setOnAction(e -> {
            home(stage);
        });
        VBox v = new VBox(txt, num, block, h, errMsg);
        v.setAlignment(Pos.CENTER);
        StackPane root = new StackPane(v);
        root.setStyle("-fx-background-color: #FFFFFF;");
        Scene scene = new Scene(root, 1080, 500);
        stage.setTitle("COMSATS Room Finder - Adding new Room");
        stage.setScene(scene);
        stage.show();
    }
    private static void saveSlot(Room room, int slotIndex, TextField sectionField){
        String section = sectionField.getText().trim();
        if(section.isEmpty()){
            section = "FREE";
        }
        room.putSection(slotIndex, section);
        sectionField.setText(section);
    }

    static void setTime(Stage stage, Room room) {
        Label txt = new Label("   SET TIMETABLE (Leave empty for free slots)");
        Label slot1Text = new Label("8 AM");
        TextField slot1Class = new TextField();
        slot1Class.setPromptText("Section");
        slot1Class.setPrefWidth(65);
        Button slot1Btn = new Button("Set");
        slot1Btn.setPrefWidth(65);
        VBox slot1 = new VBox(5, slot1Text, slot1Class, slot1Btn);
        slot1Btn.setOnAction(e -> saveSlot(room, 0, slot1Class));

        Label slot2Text = new Label("9 AM");
        TextField slot2Class = new TextField();
        slot2Class.setPromptText("Section");
        slot2Class.setPrefWidth(65);
        Button slot2Btn = new Button("Set");
        slot2Btn.setPrefWidth(65);
        VBox slot2 = new VBox(5, slot2Text, slot2Class, slot2Btn);
        slot2Btn.setOnAction(e -> saveSlot(room, 1, slot2Class));

        Label slot3Text = new Label("10 AM");
        TextField slot3Class = new TextField();
        slot3Class.setPromptText("Section");
        slot3Class.setPrefWidth(65);
        Button slot3Btn = new Button("Set");
        slot3Btn.setPrefWidth(65);
        VBox slot3 = new VBox(5, slot3Text, slot3Class, slot3Btn);
        slot3Btn.setOnAction(e -> saveSlot(room, 2, slot3Class));

        Label slot4Text = new Label("11 AM");
        TextField slot4Class = new TextField();
        slot4Class.setPromptText("Section");
        slot4Class.setPrefWidth(65);
        Button slot4Btn = new Button("Set");
        slot4Btn.setPrefWidth(65);
        VBox slot4 = new VBox(5, slot4Text, slot4Class, slot4Btn);
        slot4Btn.setOnAction(e -> saveSlot(room, 3, slot4Class));

        Label slot5Text = new Label("12 PM");
        TextField slot5Class = new TextField();
        slot5Class.setPromptText("Section");
        slot5Class.setPrefWidth(65);
        Button slot5Btn = new Button("Set");
        slot5Btn.setPrefWidth(65);
        VBox slot5 = new VBox(5, slot5Text, slot5Class, slot5Btn);
        slot5Btn.setOnAction(e -> saveSlot(room, 4, slot5Class));

        Label slot6Text = new Label("1 PM");
        TextField slot6Class = new TextField();
        slot6Class.setPromptText("Section");
        slot6Class.setPrefWidth(65);
        Button slot6Btn = new Button("Set");
        slot6Btn.setPrefWidth(65);
        VBox slot6 = new VBox(5, slot6Text, slot6Class, slot6Btn);
        slot6Btn.setOnAction(e -> saveSlot(room, 5, slot6Class));

        Label slot7Text = new Label("2 PM");
        TextField slot7Class = new TextField();
        slot7Class.setPromptText("Section");
        slot7Class.setPrefWidth(65);
        Button slot7Btn = new Button("Set");
        slot7Btn.setPrefWidth(65);
        VBox slot7 = new VBox(5, slot7Text, slot7Class, slot7Btn);
        slot7Btn.setOnAction(e -> saveSlot(room, 6, slot7Class));

        Label slot8Text = new Label("3 PM");
        TextField slot8Class = new TextField();
        slot8Class.setPromptText("Section");
        slot8Class.setPrefWidth(65);
        Button slot8Btn = new Button("Set");
        slot8Btn.setPrefWidth(65);
        VBox slot8 = new VBox(5, slot8Text, slot8Class, slot8Btn);
        slot8Btn.setOnAction(e -> saveSlot(room, 7, slot8Class));

        Label slot9Text = new Label("4 PM");
        TextField slot9Class = new TextField();
        slot9Class.setPromptText("Section");
        slot9Class.setPrefWidth(65);
        Button slot9Btn = new Button("Set");
        slot9Btn.setPrefWidth(65);
        VBox slot9 = new VBox(5, slot9Text, slot9Class, slot9Btn);
        slot9Btn.setOnAction(e -> saveSlot(room, 8, slot9Class));

        Label slot10Text = new Label("5 PM");
        TextField slot10Class = new TextField();
        slot10Class.setPromptText("Section");
        slot10Class.setPrefWidth(65);
        Button slot10Btn = new Button("Set");
        slot10Btn.setPrefWidth(65);
        VBox slot10 = new VBox(5, slot10Text, slot10Class, slot10Btn);
        slot10Btn.setOnAction(e -> saveSlot(room, 9, slot10Class));

        Label slot11Text = new Label("6 PM");
        TextField slot11Class = new TextField();
        slot11Class.setPromptText("Section");
        slot11Class.setPrefWidth(65);
        Button slot11Btn = new Button("Set");
        slot11Btn.setPrefWidth(65);
        VBox slot11 = new VBox(5, slot11Text, slot11Class, slot11Btn);
        slot11Btn.setOnAction(e -> saveSlot(room, 10, slot11Class));

        Label slot12Text = new Label("7 PM");
        TextField slot12Class = new TextField();
        slot12Class.setPromptText("Section");
        slot12Class.setPrefWidth(65);
        Button slot12Btn = new Button("Set");
        slot12Btn.setPrefWidth(65);
        VBox slot12 = new VBox(5, slot12Text, slot12Class, slot12Btn);
        slot12Btn.setOnAction(e -> saveSlot(room, 11, slot12Class));
        HBox time = new HBox(5, slot1, slot2, slot3, slot4, slot5, slot6, slot7, slot8, slot9, slot10, slot11, slot12);
        time.setAlignment(Pos.CENTER);
        Button set = new Button("               Set Timetable               ");
        set.setOnAction(e -> {
            home(stage);
        });
        set.setStyle("-fx-background-color : #0040ff; -fx-text-fill: #FFFFFF;");

        VBox v = new VBox(txt, time, set);
        v.setAlignment(Pos.CENTER);
        StackPane root = new StackPane(v);
        root.setStyle("-fx-background-color: #FFFFFF;");
        Scene scene = new Scene(root, 1080, 500);
        stage.setTitle("COMSATS Room Finder - Set room time table");
        stage.setScene(scene);
        stage.show();
    }
    static void findRoom(String s, Stage stage){
        RoomQuery rQuery = new RoomQuery();
        System.out.println("No err in main class");
        rQuery.FindRoom(s, rooms);
        Label q = new Label("  Search Results for " + s);
        q.setStyle(
            "-fx-font-size : 25;"
        );
        Label heading = new Label(String.format("%-20s %-20s %-20s %-20s%n","   ROOM NUMBER", "DEPT/BLOCK", "CLASS", "TIME"));
        heading.setStyle("-fx-font-family: 'Monospaced'; -fx-font-weight: bold;");
        Label data = new Label();
        data.setText(rQuery.FindRoom(s, rooms));
        VBox ver = new VBox(q, heading, data);
        StackPane root = new StackPane(ver);
        root.setStyle("-fx-background-color: #FFFFFF;");
        Scene scene = new Scene(root, 1080, 500);
        stage.setTitle("COMSATS Room Finder");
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
            findRoom(field.getText(), stage);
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
        Label l1 = new Label();
        String ts = "";
        getTime(l1);
        if(clockTimeline != null){
            clockTimeline.stop();
        }
        clockTimeline = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> getTime(l1))
        );
        clockTimeline.setCycleCount(Animation.INDEFINITE);
        clockTimeline.play();

        l1.setStyle("-fx-font-size: 25px;");
        Button printBtn = new Button(" Export ");
        HBox appBar = new HBox(l1, printBtn);
        Label heading = new Label(String.format("%-20s %-20s %-20s%n","   ROOM NUMBER", "DEPT/BLOCK", "CLASS"));
        heading.setStyle("-fx-font-family: 'Monospaced'; -fx-font-weight: bold;");
        Label slotData = new Label(getSlotsData());
        slotData.setStyle("-fx-font-family: 'Monospaced';");
        if(clockTimeline2 != null){
            clockTimeline2.stop();
        }
        clockTimeline2 = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> slotData.setText(getSlotsData()))
        );
        clockTimeline2.setCycleCount(Animation.INDEFINITE);
        clockTimeline2.play();
        VBox cent = new VBox(appBar,heading, slotData);
        ScrollPane scrollPane = new ScrollPane(cent);
        scrollPane.setFitToWidth(true);
        HBox hor = new HBox(ver, scrollPane);
        StackPane root = new StackPane(hor);
        root.setStyle("-fx-background-color: #FFFFFF;");
        Scene scene = new Scene(root, 1080, 500);
        stage.setTitle("COMSATS Room Finder");
        stage.setScene(scene);
        stage.show();
    }
    static void getTime(Label l){
        LocalTime now = LocalTime.now();
        l.setText("   Current Slot : " + now.format(DateTimeFormatter.ofPattern("HH:mm:ss")) + "                                                                      ");
    }
    static String getSlotsData(){
        LocalTime now = LocalTime.now();
        if(rooms.isEmpty()){
            return "                                             No rooms found";
        }

        int slotIndex = now.getHour() - 8;
        if(slotIndex < 0 || slotIndex >= 12){
            return "No current timetable slot";
        }

        StringBuilder data = new StringBuilder();
        for(Room room : rooms){
            data.append(room.currentSlotPrint(slotIndex));
        }
        return data.toString();
    }
    @Override
    public void start(Stage stage) {
        home(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}