import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * A simple desktop to-do list built with JavaFX.
 * Users can add and delete tasks, and the list is saved to a text file
 * so it is still there the next time the app is opened.
 *
 * @author Abdelrahman Ghazy
 */
public class TODO extends Application {

    // Tasks are stored one per line in this file, in the folder the app runs from
    private final String FILE_NAME = "tasks.txt";

    /**
     * Builds the window and connects the buttons to their actions.
     * JavaFX calls this automatically after launch().
     */
    @Override
    public void start(Stage stage) {
        // --- UI elements ---
        TextField taskInput = new TextField();
        taskInput.setPromptText("Enter a task");

        Button addButton = new Button("Add Task");
        Button deleteButton = new Button("Delete Task");

        // Shows every task; the user clicks one to select it before deleting
        ListView<String> taskList = new ListView<>();

        // Fill the list with any tasks saved from the last session
        loadTasks(taskList);

        // --- Button actions ---

        // Add: take the text from the input box and put it in the list
        addButton.setOnAction(e -> {
            String task = taskInput.getText().trim(); // trim() removes extra spaces
            if (!task.isEmpty()) { // ignore blank entries
                taskList.getItems().add(task);
                taskInput.clear(); // empty the box so the next task can be typed
            }
        });

        // Delete: remove whichever task is currently selected
        deleteButton.setOnAction(e -> {
            String selectedTask = taskList.getSelectionModel().getSelectedItem();
            if (selectedTask != null) { // null means nothing is selected
                taskList.getItems().remove(selectedTask);
            }
        });

        // --- Layout ---
        // VBox stacks its children vertically; 10 is the gap between them in pixels
        VBox layout = new VBox(10);
        layout.getChildren().addAll(taskInput, addButton, deleteButton, taskList);

        Scene scene = new Scene(layout, 400, 300); // 400 x 300 pixel window

        stage.setTitle("To-Do List App");
        stage.setScene(scene);

        // Save the list when the window is closed.
        // Note: a crash or a forced stop skips this, so recent changes would be lost.
        stage.setOnCloseRequest(e -> saveTasks(taskList));
        stage.show();
    }

    /**
     * Reads tasks.txt (if it exists) and adds each line to the list.
     *
     * @param taskList the list to fill
     */
    private void loadTasks(ListView<String> taskList) {
        try {
            // On the very first run there is no file yet, so there is nothing to load
            if (Files.exists(Paths.get(FILE_NAME))) {
                BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
                String line;
                // readLine() returns null when the end of the file is reached
                while ((line = reader.readLine()) != null) {
                    taskList.getItems().add(line);
                }
                reader.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Writes every task in the list to tasks.txt, one per line,
     * replacing whatever was in the file before.
     *
     * @param taskList the list to save
     */
    private void saveTasks(ListView<String> taskList) {
        // try-with-resources closes the writer automatically, even if an error occurs
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (String task : taskList.getItems()) {
                writer.write(task);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /** Starts the JavaFX application, which then calls start(). */
    public static void main(String[] args) {
        launch();
    }
}
