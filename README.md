# COMSATS Room Finder

![COMSATS Room Finder](thumbnail.png)

A JavaFX desktop application for managing and viewing daily classroom and laboratory schedules at COMSATS University Islamabad. The application allows users to add rooms, assign sections to 12 hourly slots, search room schedules, find where a section is scheduled, and export the current timetable as an HTML file.

## Features

- Add classrooms or laboratories with a block and room number
- Create a timetable with 12 class slots
- Search for a room and view its complete timetable
- Search by section name to find its room and schedule time
- Display the current timetable slot using the system clock
- Export the current timetable to `Data-Export.html`
- Use a JavaFX graphical interface with COMSATS branding

## Technologies

- Java
- JavaFX
- Object-oriented programming
- HTML export

## Project Structure

```text
com/
  roomFinder/
    app/
      MainApp.java       # JavaFX application and main entry point
      Room.java          # Base room model and timetable data
      Classroom.java     # Classroom implementation
      Lab.java           # Laboratory implementation
      Query.java         # Query interface
      RoomQuery.java     # Room and section timetable search logic
bin/                   # Compiled Java classes
Data-Export.html       # Generated timetable export
logo.png               # Application logo
thumbnail.png          # Project preview image
.vscode/               # VS Code Java and JavaFX configuration
```

## UML

See [UML.md](UML.md) for the application's Mermaid class diagram.

## Requirements

- Java Development Kit (JDK) 11 or later
- JavaFX SDK
- VS Code with the Java extension pack (recommended)

The repository expects JavaFX libraries at `C:\JavaFX\lib`. If JavaFX is installed elsewhere, update the Java project library path in [.vscode/settings.json](.vscode/settings.json).

## Running the Project

### VS Code

1. Install the JDK and JavaFX SDK.
2. Open this project folder in VS Code.
3. Make sure `.vscode/settings.json` references the JavaFX library directory.
4. Open [MainApp.java](com/roomFinder/app/MainApp.java).
5. Run the `main` method or launch `roomFinder.app.MainApp` from VS Code.

### Command Line

Windows PowerShell example:

```powershell
javac --module-path "C:\JavaFX\lib" --add-modules javafx.controls,javafx.fxml -d bin (Get-ChildItem -Recurse com -Filter *.java).FullName
java --module-path "C:\JavaFX\lib" --add-modules javafx.controls,javafx.fxml -cp bin roomFinder.app.MainApp
```

Run both commands from the project root. Adjust the JavaFX path if the SDK is installed in another location.

## How to Use

1. Select **Add New Room**.
2. Enter a room number and block name.
3. Choose whether the room is a classroom or laboratory.
4. Enter section names in the 12 timetable slots.
5. Use **Find Room** to view a room's full schedule.
6. Use **Class TimeTable** to search by section name.
7. Select **Export** to save the current timetable as `Data-Export.html`.

## Data and Export Notes

- Room information is kept in memory while the application is running.
- Timetable data is not currently persisted after the application closes.
- The application determines the current slot from the system time, where slot 1 begins at 08:00 and slot 12 ends at 19:59.
- Opening `Data-Export.html` in a browser displays the exported current timetable.

## Authors

- MUHAMMAD TALHA ASIF (SP26-BSE-064)
- IMDADULLAH NASIR (SP26-BSE-096)
- SHERAZ (SP26-BSE-080)

Developed as an Object-Oriented Programming laboratory project.