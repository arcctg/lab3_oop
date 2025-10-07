package org.arcctg.lab3_oop;

import java.net.URL;
import java.util.Arrays;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import lombok.Setter;
import org.arcctg.lab3_oop.editors.EllipseEditor;
import org.arcctg.lab3_oop.editors.LineEditor;
import org.arcctg.lab3_oop.editors.PointEditor;
import org.arcctg.lab3_oop.editors.RectEditor;
import org.arcctg.lab3_oop.editors.ShapeEditor;
import org.arcctg.lab3_oop.shapes.Shape;

public class ShapeObjectsEditor implements Initializable {
    private static final int ARRAY_SIZE = 117;

    @FXML private Canvas canvas;
    @FXML private Button pointButton;
    @FXML private Button lineButton;
    @FXML private Button rectButton;
    @FXML private Button ellipseButton;

    @Setter
    private Stage stage;
    private final Shape[] shapes = new Shape[ARRAY_SIZE];
    private Button[] buttons;
    private ShapeEditor currentEditor;
    private GraphicsContext gc;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupCanvasEvents();
        gc = canvas.getGraphicsContext2D();
        initializeButtons();
        clearButtonSelection();
    }

    @FXML
    public void startPointEditor() {
        currentEditor = new PointEditor(gc, shapes);
        updateTitle("Точка");
        updateButtonSelection(pointButton);
    }
    
    @FXML
    public void startLineEditor() {
        currentEditor = new LineEditor(gc, shapes);
        updateTitle("Лінія");
        updateButtonSelection(lineButton);
    }
    
    @FXML
    public void startRectEditor() {
        currentEditor = new RectEditor(gc, shapes);
        updateTitle("Прямокутник");
        updateButtonSelection(rectButton);
    }
    
    @FXML
    public void startEllipseEditor() {
        currentEditor = new EllipseEditor(gc, shapes);
        updateTitle("Еліпс");
        updateButtonSelection(ellipseButton);
    }

    @FXML
    private void handleClear() {
        clearAll();
        if (currentEditor != null) {
            currentEditor.onPaint();
        }
    }

    @FXML
    private void handleExit() {
        System.exit(0);
    }

    @FXML
    public void handleAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Про програму");
        alert.setHeaderText("Графічний редактор");
        alert.setContentText(
            """
            Лабораторна робота №3
            Розробка графічного редактора об'єктів
            
            Варіант: 17
            Масив: статичний, 117 елементів
            Гумовий слід: суцільна червона лінія
            Прямокутник: від центру, сіре заповнення
            Еліпс: по кутам, без заповнення
            Позначка режиму: в заголовку вікна
            Тулбар: кнопки для вибору інструментів малювання"""
        );
        alert.showAndWait();
    }

    private void setupCanvasEvents() {
        canvas.setOnMousePressed(this::onMousePressed);
        canvas.setOnMouseReleased(this::onMouseReleased);
        canvas.setOnMouseDragged(this::onMouseDragged);
    }

    private void onMousePressed(MouseEvent event) {
        if (currentEditor != null) {
            currentEditor.onLBDown(event);
        }
    }

    private void onMouseReleased(MouseEvent event) {
        if (currentEditor != null) {
            currentEditor.onLBUp(event);
        }
    }

    private void onMouseDragged(MouseEvent event) {
        if (currentEditor != null) {
            currentEditor.onMouseMove(event);
        }
    }

    private void updateTitle(String shapeName) {
        if (stage != null) {
            Platform.runLater(() -> stage.setTitle("Графічний редактор - " + shapeName));
        }
    }

    private void clearAll() {
        Arrays.fill(shapes, null);
    }

    private void initializeButtons() {
        buttons = new Button[]{pointButton, lineButton, rectButton, ellipseButton};
    }

    private void updateButtonSelection(Button selectedButton) {
        clearButtonSelection();

        if (selectedButton != null) {
            selectedButton.setStyle(
                "-fx-background-color: #b8edf1; " +
                "-fx-background-radius: 8; " +
                "-fx-border-radius: 8; " +
                "-fx-border-color: #87dbec; "
            );
        }
    }

    private void clearButtonSelection() {
        String defaultStyle =
            "-fx-background-color: #fafafa; " +
            "-fx-background-radius: 8; " +
            "-fx-border-radius: 8; " +
            "-fx-border-color: #c0c0c0; ";

        for (Button button : buttons) {
            if (button != null) {
                button.setStyle(defaultStyle);
            }
        }
    }
}
