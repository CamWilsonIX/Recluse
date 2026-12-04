package end.nihil.ui.components;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class StatCard extends VBox {

    private static final String FONT_FAMILY = "DM Sans";
    private static final String TEXT = "#D7D7D7";
    private static final String MUTED_TEXT = "#9DA0A6";

    public StatCard(String title, String value, String detail) {
        super(7);
        setPadding(new Insets(18));
        setPrefWidth(230);
        setStyle("""
                -fx-background-color: #313335;
                -fx-background-radius: 12;
                -fx-border-color: #45494A;
                -fx-border-radius: 12;
                """);

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font(FONT_FAMILY, 13));
        titleLabel.setTextFill(Color.web(MUTED_TEXT));

        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font(FONT_FAMILY, FontWeight.SEMI_BOLD, 24));
        valueLabel.setTextFill(Color.web(TEXT));

        Label detailLabel = new Label(detail);
        detailLabel.setFont(Font.font(FONT_FAMILY, 13));
        detailLabel.setTextFill(Color.web(MUTED_TEXT));

        getChildren().addAll(titleLabel, valueLabel, detailLabel);
    }
}
