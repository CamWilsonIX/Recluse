package end.nihil.ui;

import end.nihil.controller.DashboardController;
import end.nihil.ui.components.StatCard;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class DashboardView {

    private static final String FONT_FAMILY = "DM Sans";
    private static final String TEXT = "#D7D7D7";
    private static final String MUTED_TEXT = "#9DA0A6";

    private final DashboardController controller;

    public DashboardView(DashboardController controller) {
        this.controller = controller;
    }

    public VBox createDashboard() {
        VBox content = pageContainer();

        HBox heading = new HBox(20);
        heading.setAlignment(Pos.CENTER_LEFT);

        VBox headingText = new VBox(3);
        headingText.getChildren().addAll(
                pageTitle("Overview"),
                mutedLabel("A calm place to keep your invoices moving."));

        Region headingSpacer = new Region();
        HBox.setHgrow(headingSpacer, Priority.ALWAYS);

        Button newInvoice = primaryButton("New invoice");
        newInvoice.setOnAction(event -> controller.showNewInvoice());
        heading.getChildren().addAll(headingText, headingSpacer, newInvoice);

        HBox cards = new HBox(14,
                new StatCard("This month", "€0.00", "No invoices yet"),
                new StatCard("Outstanding", "€0.00", "Nothing awaiting payment"),
                new StatCard("Paid", "€0.00", "A clean slate"));

        VBox invoices = new VBox(1,
                invoiceRow("No invoices yet", "Create your first invoice to see it here", "—", MUTED_TEXT));

        content.getChildren().addAll(heading, cards, sectionTitle("Recent invoices"), invoices);
        return content;
    }

    public VBox createInvoiceForm() {
        VBox content = pageContainer();
        content.getChildren().addAll(
                pageTitle("New invoice"),
                mutedLabel("This is a simple starting point. We’ll refine the workflow together."));

        GridPane form = new GridPane();
        form.setHgap(16);
        form.setVgap(12);
        form.setPadding(new Insets(24, 0, 10, 0));

        TextField customer = input("Customer name");
        TextField description = input("What are you billing for?");
        TextField quantity = input("1");
        TextField unitPrice = input("0.00");

        ComboBox<Integer> vat = new ComboBox<>();
        vat.getItems().addAll(0, 4, 10, 21);
        vat.setValue(21);
        vat.setPrefWidth(180);

        Label total = largeLabel("Total: €0.00");

        Runnable updateTotal = () -> {
            try {
                double quantityValue = Double.parseDouble(quantity.getText().replace(',', '.'));
                double priceValue = Double.parseDouble(unitPrice.getText().replace(',', '.'));
                double vatValue = vat.getValue() / 100.0;
                double amount = quantityValue * priceValue * (1 + vatValue);
                total.setText(String.format("Total: €%.2f", amount));
            } catch (NumberFormatException exception) {
                total.setText("Total: —");
            }
        };

        quantity.textProperty().addListener((observable, oldValue, newValue) -> updateTotal.run());
        unitPrice.textProperty().addListener((observable, oldValue, newValue) -> updateTotal.run());
        vat.valueProperty().addListener((observable, oldValue, newValue) -> updateTotal.run());

        addField(form, 0, "Customer", customer);
        addField(form, 1, "Description", description);
        addField(form, 2, "Quantity", quantity);
        addField(form, 3, "Unit price", unitPrice);
        addField(form, 4, "IVA", vat);

        Button save = primaryButton("Save draft");
        Label feedback = mutedLabel("");
        save.setOnAction(event -> feedback.setText("Draft created locally for this session."));

        Button back = secondaryButton("Back to overview");
        back.setOnAction(event -> controller.showDashboard());

        HBox actions = new HBox(10, save, back);
        actions.setAlignment(Pos.CENTER_LEFT);
        content.getChildren().addAll(form, total, actions, feedback);
        return content;
    }

    public VBox createInvoicesPlaceholder() {
        VBox page = createSimplePage("Invoices", "Your saved invoices will appear here.");
        Button newInvoice = primaryButton("Create invoice");
        newInvoice.setOnAction(event -> controller.showNewInvoice());
        page.getChildren().add(newInvoice);
        return page;
    }

    public VBox createSimplePage(String title, String subtitle) {
        VBox page = pageContainer();
        page.getChildren().addAll(pageTitle(title), mutedLabel(subtitle));
        return page;
    }

    private void addField(GridPane form, int row, String labelText, Node field) {
        Label label = new Label(labelText);
        label.setFont(Font.font(FONT_FAMILY, FontWeight.SEMI_BOLD, 13));
        label.setTextFill(Color.web(TEXT));
        form.add(label, 0, row);
        form.add(field, 1, row);
    }

    private TextField input(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setPrefWidth(360);
        field.setPadding(new Insets(10));
        return field;
    }

    private VBox pageContainer() {
        VBox page = new VBox(22);
        page.setPadding(new Insets(34));
        return page;
    }

    private HBox invoiceRow(String name, String detail, String status, String statusColor) {
        Label nameLabel = new Label(name);
        nameLabel.setFont(Font.font(FONT_FAMILY, FontWeight.SEMI_BOLD, 14));
        nameLabel.setTextFill(Color.web(TEXT));

        VBox text = new VBox(3, nameLabel, mutedLabel(detail));
        HBox.setHgrow(text, Priority.ALWAYS);

        Label statusLabel = new Label(status);
        statusLabel.setTextFill(Color.web(statusColor));
        statusLabel.setFont(Font.font(FONT_FAMILY, 13));

        HBox row = new HBox(16, text, statusLabel);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(15, 16, 15, 16));
        row.setStyle("""
                -fx-background-color: #313335;
                -fx-border-color: #45494A;
                -fx-border-width: 0 0 1 0;
                """);
        return row;
    }

    private Label pageTitle(String text) {
        Label label = new Label(text);
        label.setFont(Font.font(FONT_FAMILY, FontWeight.SEMI_BOLD, 28));
        label.setTextFill(Color.web(TEXT));
        return label;
    }

    private Label sectionTitle(String text) {
        Label label = new Label(text);
        label.setFont(Font.font(FONT_FAMILY, FontWeight.SEMI_BOLD, 18));
        label.setTextFill(Color.web(TEXT));
        label.setPadding(new Insets(12, 0, 0, 0));
        return label;
    }

    private Label largeLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font(FONT_FAMILY, FontWeight.SEMI_BOLD, 24));
        label.setTextFill(Color.web(TEXT));
        return label;
    }

    private Label mutedLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font(FONT_FAMILY, 13));
        label.setTextFill(Color.web(MUTED_TEXT));
        return label;
    }

    private Button primaryButton(String text) {
        Button button = new Button(text);
        button.setFont(Font.font(FONT_FAMILY, FontWeight.SEMI_BOLD, 13));
        button.setTextFill(Color.web("#304238"));
        button.setPadding(new Insets(11, 18, 11, 18));
        button.setStyle("""
                -fx-background-color: #365880;
                -fx-text-fill: #FFFFFF;
                -fx-background-radius: 8;
                -fx-cursor: hand;
                """);
        return button;
    }

    private Button secondaryButton(String text) {
        Button button = new Button(text);
        button.setFont(Font.font(FONT_FAMILY, 13));
        button.setTextFill(Color.web(TEXT));
        button.setPadding(new Insets(11, 18, 11, 18));
        button.setStyle("""
                -fx-background-color: #3C3F41;
                -fx-border-color: #5A5D60;
                -fx-border-radius: 8;
                -fx-background-radius: 8;
                -fx-cursor: hand;
                """);
        return button;
    }
}
