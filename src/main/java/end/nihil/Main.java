package end.nihil;

import end.nihil.controller.DashboardController;
import end.nihil.ui.Sidebar;
import end.nihil.ui.TitleBar;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.InputStream;

public class Main extends Application {

    private static final String BACKGROUND = "#2B2B2B";

    @Override
    public void start(Stage stage) {
        loadFonts();

        BorderPane application = new BorderPane();
        application.setStyle("-fx-background-color: " + BACKGROUND + ";");
        HBox topBar = new HBox();
        application.setTop(topBar);
        application.setTop(new TitleBar(stage));

        DashboardController controller = new DashboardController(application);
        application.setLeft(new Sidebar(controller));
        application.setCenter(controller.createDashboard());

        stage.initStyle(StageStyle.UNDECORATED);
        Scene scene = new Scene(application, 1100, 700);
        stage.setTitle("Recluse");
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.setScene(scene);
        stage.show();
    }

    private void loadFonts() {
        loadFont("/Fonts/DM Sans/DMSans-Regular.ttf");
        loadFont("/Fonts/DM Sans/DMSans-SemiBold.ttf");
    }

    private void loadFont(String resourcePath) {
        try (InputStream fontStream = Main.class.getResourceAsStream(resourcePath)) {
            if (fontStream == null || Font.loadFont(fontStream, 14) == null) {
                throw new IllegalStateException("Could not load font: " + resourcePath);
            }
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
