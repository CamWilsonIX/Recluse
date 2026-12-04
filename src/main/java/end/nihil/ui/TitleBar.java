package end.nihil.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class TitleBar extends HBox {

    private static final String FONT_FAMILY = "DM Sans";
    private static final String TEXT = "#D7D7D7";

    private double windowDragOffsetX;
    private double windowDragOffsetY;

    public TitleBar(Stage stage) {
        super(6);
        setAlignment(Pos.CENTER_RIGHT);
        setPadding(new Insets(8, 10, 8, 16));
        setStyle("-fx-background-color: #252526;");

        Label title = new Label("Recluse");
        title.setFont(Font.font(FONT_FAMILY, FontWeight.SEMI_BOLD, 25));
        title.setTextFill(Color.web(TEXT));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button minimize = windowButton("─");
        minimize.setOnAction(event -> stage.setIconified(true));

        Button maximize = windowButton("◱");
        maximize.setOnAction(event -> stage.setMaximized(!stage.isMaximized()));

        Button close = windowButton("✕");
        close.setOnAction(event -> stage.close());

        getChildren().addAll(title, spacer, minimize, maximize, close);

        setOnMousePressed(event -> {
            windowDragOffsetX = event.getSceneX();
            windowDragOffsetY = event.getSceneY();
        });

        setOnMouseDragged(event -> {
            if (!stage.isMaximized()) {
                stage.setX(event.getScreenX() - windowDragOffsetX);
                stage.setY(event.getScreenY() - windowDragOffsetY);
            }
        });
    }

    private Button windowButton(String text) {
        Button button = new Button(text);
        button.setPrefSize(30, 25);
        button.setPadding(Insets.EMPTY);
        button.setTextFill(Color.web(TEXT));
        button.setStyle("""
                -fx-background-color: transparent;
                -fx-background-radius: 4;
                -fx-font-size: 15px;
                -fx-cursor: hand;
                """);
        return button;
    }
}
