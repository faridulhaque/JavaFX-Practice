package com.farid;

import javafx.stage.Stage;

import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.paint.Color;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import java.io.File;

import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;

import javafx.scene.control.Alert;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.ButtonType;

import javafx.scene.web.WebView;
import javafx.scene.web.WebEngine;
import javafx.concurrent.Task;
import javafx.scene.control.ProgressBar;

import javafx.scene.control.MenuBar;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCombination;

import java.util.prefs.Preferences;

public class App extends Application {

    public static class Student {
        private String name;
        private int age;
        private String course;

        public Student(String name, int age, String course) {
            this.name = name;
            this.age = age;
            this.course = course;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public String getCourse() {
            return course;
        }
    }

    @Override
    public void start(Stage stage) {
        // celsiusConverter(stage);
        // buttonCounter(stage);
        // shoppingList(stage);

        // comboBoxExample(stage);

        // studentTable(stage);

        // graphicsShape(stage);

        // canvasDrawing(stage);

        // imageViewer(stage);

        // stopWatch(stage);

        // dialogForm(stage);

        // miniBrowser(stage);

        // multipleWindow(stage);
        // backgroundTask(stage);

        // resourceAndShortcut(stage);

        preferencesExample(stage);

    }

    public void preferencesExample(Stage stage) {
        Preferences preferences = Preferences.userNodeForPackage(App.class);

        ComboBox<String> themeBox = new ComboBox<>();
        themeBox.getItems().addAll("Light", "Dark");

        themeBox.setValue(
                preferences.get("theme", "right"));

        Button saveButton = new Button("save theme");
        Label statusLabel = new Label("Current theme: " + themeBox.getValue());
        saveButton.setOnAction(evt -> {
            String selectedTheme = themeBox.getValue();
            preferences.put("theme box", selectedTheme);
            statusLabel.setText("Saved Theme: " + selectedTheme);
        });
        VBox root = new VBox(15);
        root.getChildren().addAll(
                new Label("Select Theme:"),
                themeBox,
                saveButton,
                statusLabel);

        handleStage(stage, root, "Preferences");

    }

    public void resourceAndShortcut(Stage stage) {
        Menu fileMenu = new Menu("File");
        MenuItem exitItem = new MenuItem("Exit");
        exitItem.setOnAction(evt -> stage.close());

        fileMenu.getItems().add(exitItem);

        exitItem.setAccelerator(KeyCombination.keyCombination("Ctrl+Q"));

        MenuBar menubar = new MenuBar();
        menubar.getMenus().add(fileMenu);

        Label message = new Label("Welcome to JavaFX");

        VBox root = new VBox(10);
        root.getChildren().addAll(menubar, message);
        handleStage(stage, root, "Keyboard Use");
    }

    public void backgroundTask(Stage stage) {
        ProgressBar progressBar = new ProgressBar(0);

        progressBar.setPrefWidth(300);

        Task<Void> task = new Task<>() {
            @Override
            protected Void call() throws Exception {
                for (int i = 0; i <= 10; i++) {
                    Thread.sleep(500);
                    updateProgress(i, 10);
                }
                return null;
            }
        };

        progressBar.progressProperty().bind(task.progressProperty());

        Button startButton = new Button("Start button");
        startButton.setOnAction((evt) -> {
            Thread thread = new Thread(task);
            thread.setDaemon(true);
            thread.start();

        });

        Label statusLabel = new Label("Task ongoing");

        task.setOnSucceeded(evt -> {
            statusLabel.setText("Task completed");
        });

        VBox root = new VBox(15);
        root.getChildren().addAll(progressBar, startButton, statusLabel);

        handleStage(stage, root, "Background Task");
    }

    public void multipleWindow(Stage stage) {
        Label mainLabel = new Label("This is the main window");
        Button openButton = new Button("Open Second window");

        openButton.setOnAction(evt -> {
            Stage secondStage = new Stage();
            Label secondLabel = new Label("This is the second window");

            VBox secondRoot = new VBox(10);
            secondRoot.getChildren().add(secondLabel);

            handleStage(secondStage, secondRoot, "Second Window");

        });

        VBox root = new VBox(20);
        root.getChildren().addAll(mainLabel, openButton);
        handleStage(stage, root, "Main Window");
    }

    public void miniBrowser(Stage stage) {
        TextField urlField = new TextField("https://www.google.com");

        Button goButton = new Button("Go");

        WebView webView = new WebView();

        WebEngine webEngine = webView.getEngine();

        goButton.setOnAction(evt -> {
            String url = urlField.getText().trim();
            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                url = "https://" + url;
            }
            webEngine.load(url);

        });

        HBox addressBar = new HBox(10);

        addressBar.getChildren().addAll(urlField, goButton);

        VBox root = new VBox(10);

        root.getChildren().addAll(addressBar, webView);

        VBox.setVgrow(webView, Priority.ALWAYS);

        handleStage(stage, root, "My Browser");

    }

    public void dialogForm(Stage stage) {
        Label nameLabel = new Label("No name submitted");

        Button inputButton = new Button("Enter name");

        inputButton.setOnAction(evt -> {

            TextInputDialog inputDialog = new TextInputDialog();
            inputDialog.setTitle("Name input");
            inputDialog.setHeaderText("Enter your name");
            inputDialog.setContentText("Name: ");

            inputDialog.showAndWait().ifPresent(name -> {
                Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
                confirmation.setTitle("Confirm submission");
                confirmation.setHeaderText("Submit this name");
                confirmation.setContentText(name);

                confirmation.showAndWait().ifPresent(response -> {
                    if (response == ButtonType.OK) {
                        nameLabel.setText("Name: " + name);
                    }
                });
            });
        });

        VBox root = new VBox(15);
        root.getChildren().addAll(nameLabel, inputButton);
        handleStage(stage, root, "Dialog box");

    }

    public void stopWatch(Stage stage) {
        Label timeLabel = new Label("00:00");

        int[] seconds = { 0 };

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> {
                    seconds[0]++;

                    timeLabel.setText(String.format("%02d:%02d",
                            seconds[0] / 60, seconds[0] % 60));
                }));

        timeline.setCycleCount(Timeline.INDEFINITE);
        Button startButton = new Button("Start");
        Button stopButton = new Button("Stop");
        Button resetButton = new Button("Reset");

        startButton.setOnAction(evt -> timeline.play());
        stopButton.setOnAction(evt -> timeline.pause());
        resetButton.setOnAction(evt -> {
            timeline.stop();
            seconds[0] = 0;
            timeLabel.setText("00:00");
        });

        VBox root = new VBox(15);
        root.getChildren().addAll(timeLabel, startButton, stopButton, resetButton);

        handleStage(stage, root, "Stopwatch");
    }

    public void imageViewer(Stage stage) {
        ImageView imageView = new ImageView();
        imageView.setFitWidth(500);
        imageView.setFitHeight(400);
        imageView.setPreserveRatio(true);

        Button openButton = new Button("Choose Image");

        openButton.setOnAction(evt -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select an image");

            File file = fileChooser.showOpenDialog(stage);

            if (file != null) {
                Image image = new Image(file.toURI().toString());
                imageView.setImage(image);
            }
        });

        VBox root = new VBox(10);
        root.getChildren().addAll(openButton, imageView);

        handleStage(stage, root, "Image Viewer");
    }

    public void canvasDrawing(Stage stage) {
        Canvas canvas = new Canvas(500, 400);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        canvas.setOnMousePressed(evt -> {
            gc.beginPath();
            gc.moveTo(evt.getX(), evt.getY());
            gc.stroke();

        });

        canvas.setOnMouseDragged(evt -> {
            gc.lineTo(evt.getX(), evt.getY());
            gc.stroke();

        });

        VBox root = new VBox(canvas);
        handleStage(stage, root, "Canvas Drawing");
    }

    public void graphicsShape(Stage stage) {
        Line line = new Line(20, 30, 200, 20);
        line.setStroke(Color.BLUE);
        line.setStrokeWidth(3);

        Rectangle rectangle = new Rectangle(50, 60, 120, 70);
        rectangle.setFill(Color.LIGHTBLUE);
        rectangle.setStroke(Color.BLACK);
        rectangle.setStrokeWidth(2);

        Circle circle = new Circle(50, Color.ORANGE);
        circle.setStroke(Color.RED);
        circle.setStrokeWidth(3);

        Ellipse ellipse = new Ellipse(70, 40);

        ellipse.setFill(Color.LIGHTGREEN);
        ellipse.setStroke(Color.DARKGREEN);
        ellipse.setStrokeWidth(3);

        VBox root = new VBox(15);

        root.getChildren().addAll(line, rectangle, circle, ellipse);
        handleStage(stage, root, "Graphics Practice");

    }

    public static void main(String[] args) {
        launch(args);
    }

    public void handleStage(Stage stage, VBox root, String title) {
        Scene scene = new Scene(root, 200, 300);

        stage.setTitle(title);

        stage.setScene(scene);

        stage.show();
    }

    public void studentTable(Stage stage) {
        TableView<Student> tableView = new TableView<>();

        TableColumn<Student, String> nameColumn = new TableColumn<>("Name");
        TableColumn<Student, Integer> ageColumn = new TableColumn<>("age");
        TableColumn<Student, String> courseColumn = new TableColumn<>("Course");

        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));
        courseColumn.setCellValueFactory(new PropertyValueFactory<>("course"));

        tableView.getColumns().addAll(nameColumn, ageColumn, courseColumn);

        tableView.getItems().addAll(new Student("Rahim", 22, "Programming"),
                new Student("Karim", 24, "Statistics"),
                new Student("Nadia", 21, "Computer Science"));

        VBox root = new VBox(10);
        root.getChildren().add(tableView);

        handleStage(stage, root, "Student Records");
    }

    public void comboBoxExample(Stage stage) {
        ComboBox<String> courseBox = new ComboBox<>();
        courseBox.getItems().addAll("Programming 1", "Programming 2", "Statistics", "Ethics");

        Label selectedCourse = new Label("No course selected!");

        courseBox.setOnAction(event -> {
            selectedCourse.setText("Selected: " + courseBox.getValue());
        });

        VBox root = new VBox();
        root.getChildren().addAll(courseBox, selectedCourse);

        handleStage(stage, root, "Selected Course");
    }

    public void shoppingList(Stage stage) {
        ListView<String> shoppingList = new ListView<>();

        shoppingList.getItems().addAll("Milk", "Bread", "Eggs");

        TextField itemInput = new TextField();

        itemInput.setPromptText("Enter an item");

        Button addButton = new Button("Add item");
        Button removeButton = new Button("Remove selected");

        addButton.setOnAction(event -> {
            String item = itemInput.getText().trim();
            if (!item.isEmpty()) {
                shoppingList.getItems().add(item);
                itemInput.clear();
            }
        });

        removeButton.setOnAction(event -> {
            String selectedItem = shoppingList.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                shoppingList.getItems().remove(selectedItem);
            }
        });

        VBox root = new VBox();
        root.getChildren().addAll(itemInput, addButton, shoppingList, removeButton);

        handleStage(stage, root, "Shopping List");

    }

    public void buttonCounter(Stage stage) {

        final int[] counter = { 0 };

        Label countLabel = new Label("Count: " + 0);

        Button clickButton = new Button("Click Me");

        clickButton.setOnAction(event -> {
            counter[0]++;
            countLabel.setText("Count: " + counter[0]);
        });

        VBox root = new VBox(10);
        root.getChildren().addAll(countLabel, clickButton);

        handleStage(stage, root, "Counter");

    }

    public void celsiusConverter(Stage stage) {
        Label fahrenheitOutput = new Label();

        TextField celsiusInput = new TextField();
        celsiusInput.setPromptText("Enter Celsius");

        VBox root = new VBox(10);
        root.getChildren().addAll(celsiusInput, fahrenheitOutput);

        celsiusInput.textProperty().addListener((observable, oldValue, newValue) -> {
            try {
                double celsius = Double.parseDouble(newValue);
                double fahrenheit = celsius * 9 / 5 + 32;

                fahrenheitOutput.setText(String.format("%.2f °F", fahrenheit));

            } catch (NumberFormatException e) {
                fahrenheitOutput.setText("Enter a valid number");
            }
        });

        handleStage(stage, root, "JavaFX Practice");

    }

}