# To-Do List App

A small desktop task manager built with Java and JavaFX. Add tasks, delete them, and your list is saved automatically so it is still there the next time you open the app.

## Features

- Add a task by typing it in the text field and clicking **Add Task** (blank entries are ignored)
- Select a task and click **Delete Task** to remove it
- Tasks are saved to a plain text file (`tasks.txt`) when the window is closed and loaded again on startup

## Built with

- Java
- JavaFX (developed with the OpenJFX 25 SDK in IntelliJ IDEA)

## How to run

You need a JDK and the [JavaFX SDK](https://openjfx.io/). The JDK must be new enough for the JavaFX version: JavaFX 25 needs JDK 23 or later (I built this with JavaFX 25, so use JDK 23+, or download an older JavaFX SDK that matches your JDK).

**In IntelliJ IDEA:**
1. Open the project folder.
2. Add the JavaFX SDK as a library (File → Project Structure → Libraries).
3. Add these VM options to the run configuration, replacing the path with your JavaFX `lib` folder:
   `--module-path /path/to/javafx-sdk/lib --add-modules javafx.controls`
4. Run `TODO.java`.

**From the command line:**
```
javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls src/TODO.java
java  --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls -cp src TODO
```

`tasks.txt` is created in the folder you run the program from.

## How it works

- `TODO.java` builds the interface (a `TextField`, two `Button`s and a `ListView` in a `VBox`) and handles the button events.
- `loadTasks()` reads `tasks.txt` line by line into the list when the app starts.
- `saveTasks()` writes every task in the list back to the file when the window is closed.
- `Main.java` is a minimal JavaFX window I used to confirm my setup worked.

## Limitations and ideas for next steps

- Tasks save only when the window is closed, so a crash would lose recent changes. Saving after every change would fix this.
- No way to edit a task or mark it as done.
- Possible additions: deadlines and priorities (like my linked-list task manager in a Data Structures project), sorting, and a database or JSON instead of a text file.

## Author

Abdelrahman Ghazy — Computer Science student, Rowan University
