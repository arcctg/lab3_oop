package org.arcctg.lab3_oop;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.input.MouseEvent;
import org.arcctg.lab3_oop.editors.EllipseEditor;
import org.arcctg.lab3_oop.editors.LineEditor;
import org.arcctg.lab3_oop.editors.PointEditor;
import org.arcctg.lab3_oop.editors.RectEditor;
import org.arcctg.lab3_oop.editors.ShapeEditor;
import org.arcctg.lab3_oop.icons.EllipseIcon;
import org.arcctg.lab3_oop.icons.Icon;
import org.arcctg.lab3_oop.icons.LineIcon;
import org.arcctg.lab3_oop.icons.PointIcon;
import org.arcctg.lab3_oop.icons.RectIcon;
import org.arcctg.lab3_oop.shapes.Shape;

public class ShapeObjectsEditor implements Initializable {

    private static final int ARRAY_SIZE = 118;
    private final List<Shape> shapes = new ArrayList<>(ARRAY_SIZE);
    @FXML
    private Canvas canvas;
    @FXML
    private Button pointButton;
    @FXML
    private Button lineButton;
    @FXML
    private Button rectButton;
    @FXML
    private Button ellipseButton;
    @FXML
    private RadioMenuItem pointMenuItem;
    @FXML
    private RadioMenuItem lineMenuItem;
    @FXML
    private RadioMenuItem rectMenuItem;
    @FXML
    private RadioMenuItem ellipseMenuItem;
    private Button[] buttons;
    private ShapeEditor currentEditor;
    private GraphicsContext gc;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupCanvasEvents();
        gc = canvas.getGraphicsContext2D();
        initializeButtons();
        clearButtonSelection();
        setupButtonIcons();
    }

    @FXML
    public void startPointEditor() {
        currentEditor = new PointEditor(gc, shapes);
        updateToolBarSelection(pointButton);
        selectMenuItem(pointMenuItem);
    }

    @FXML
    public void startLineEditor() {
        currentEditor = new LineEditor(gc, shapes);
        updateToolBarSelection(lineButton);
        selectMenuItem(lineMenuItem);
    }

    @FXML
    public void startRectEditor() {
        currentEditor = new RectEditor(gc, shapes);
        updateToolBarSelection(rectButton);
        selectMenuItem(rectMenuItem);
    }

    @FXML
    public void startEllipseEditor() {
        currentEditor = new EllipseEditor(gc, shapes);
        updateToolBarSelection(ellipseButton);
        selectMenuItem(ellipseMenuItem);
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
                
                Варіант: 18
                Масив: динамічний, 118 елементів
                Гумовий слід: пунктирна червона лінія
                Прямокутник: по кутам, чорний контур без заповнення
                Еліпс: від центру, чорний контур з сірим заповненням
                Позначка режиму: в меню
                Тулбар: кнопки для вибору інструментів малювання""");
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

    private void clearAll() {
        shapes.clear();
    }

    private void initializeButtons() {
        buttons = new Button[]{pointButton, lineButton, rectButton, ellipseButton};
    }

    private void updateToolBarSelection(Button selectedButton) {
        clearButtonSelection();

        if (selectedButton != null) {
            selectedButton.setStyle(
                "-fx-background-color: #b8edf1; " +
                    "-fx-background-radius: 8; " +
                    "-fx-border-radius: 8; " +
                    "-fx-border-color: #87dbec; ");
        }
    }

    private void clearButtonSelection() {
        String defaultStyle = "-fx-background-color: #fafafa; " +
            "-fx-background-radius: 8; " +
            "-fx-border-radius: 8; " +
            "-fx-border-color: #c0c0c0; ";

        for (Button button : buttons) {
            if (button != null) {
                button.setStyle(defaultStyle);
            }
        }
    }

    private void setupButtonIcons() {
        pointButton.setGraphic(createIcon(new PointIcon()));
        lineButton.setGraphic(createIcon(new LineIcon()));
        rectButton.setGraphic(createIcon(new RectIcon()));
        ellipseButton.setGraphic(createIcon(new EllipseIcon()));
    }

    private Canvas createIcon(Icon icon) {
        return icon.createCanvas();
    }

    private void selectMenuItem(RadioMenuItem item) {
        item.setSelected(true);
    }
}
