# COMSATS Room Finder - UML Class Diagram

```mermaid
classDiagram
    class MainApp {
        <<JavaFX Application>>
        -static ArrayList~Room~ rooms
        -static Timeline clockTimeline
        -static Timeline clockTimeline2
        +static void main(String[] args)
        +void start(Stage stage)
        +static void home(Stage stage)
        +static void addNewRoom(Stage stage)
        +static void searchClassTime(Stage stage)
        -static void saveSlot(Room room, int slotIndex, TextField sectionField)
        +static void setTime(Stage stage, Room room)
        +static void findRoom(String roomName, Stage stage)
        +static void about(Stage stage)
        -static void getTime(Label label)
        -static String getSlotsData()
    }

    class Room {
        <<abstract>>
        -String block
        -String roomNumber
        -String[] sections
        +Room(String block, String roomNumber)
        +String[] getSectionsList()
        +void putSection(int index, String section)
        +String getBlock()
        +String getRoomNumber()
        +String getSection(int index)
        +void display(Stage stage)
        +void printTimeSlots()
        +String currentSlotPrint(int index)
        +String currentSlotPrintAll()
    }

    class Classroom {
        +Classroom(String block, String roomNumber)
        +void display(Stage stage)
    }

    class Lab {
        +Lab(String block, String roomNumber)
        +void display(Stage stage)
    }

    class Query {
        <<interface>>
        +String FindRoom(String roomName, ArrayList~Room~ rooms)
        +String classTimeTable(String classname, ArrayList~Room~ rooms)
    }

    class RoomQuery {
        +String FindRoom(String roomName, ArrayList~Room~ rooms)
        +String classTimeTable(String classname, ArrayList~Room~ rooms)
    }

    MainApp "1" *-- "0..*" Room : manages
    MainApp ..> RoomQuery : creates
    Room <|-- Classroom
    Room <|-- Lab
    Query <|.. RoomQuery : implements
    RoomQuery ..> Room : queries