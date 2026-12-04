package end.nihil.ui;

import end.nihil.controller.DashboardController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class Sidebar extends VBox {

    private static final String FONT_FAMILY = "DM Sans";
    private static final String TEXT = "#D7D7D7";
    private static final String MUTED_TEXT = "#9DA0A6";

    public Sidebar(DashboardController controller) {
        super(8);
        setPadding(new Insets(28, 18, 22, 18));
        setPrefWidth(220);
        setStyle("-fx-background-color: #252526;");

        Button overview = navigationButton("Overview");
        overview.setOnAction(event -> controller.showDashboard());

        Button invoices = navigationButton("Invoices");
        invoices.setOnAction(event -> controller.showInvoices());

        Button customers = navigationButton("Customers");
        customers.setOnAction(event -> controller.showSimplePage(
                "Customers", "Your customers will appear here."));

        Button settings = navigationButton("Settings");
        settings.setOnAction(event -> controller.showSimplePage(
                "Settings", "Application settings will appear here."));

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Label version = new Label("Recluse \u00B7 early template");
        version.setTextFill(Color.web(MUTED_TEXT));
        version.setFont(Font.font(FONT_FAMILY, 12));

        getChildren().addAll(overview, invoices, customers, settings, spacer, version);
    }

    private Button navigationButton(String text) {
        Button button = new Button(text);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setPadding(new Insets(11, 12, 11, 12));
        button.setFont(Font.font(FONT_FAMILY, 14));
        button.setTextFill(Color.web(TEXT));
        button.setStyle("""
                -fx-background-color: transparent;
                -fx-background-radius: 8;
                -fx-cursor: hand;
                """);
        return button;
    }
}
