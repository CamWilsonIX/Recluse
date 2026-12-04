package end.nihil.controller;

import end.nihil.ui.DashboardView;
import javafx.scene.layout.BorderPane;

public class DashboardController {

    private final BorderPane application;
    private final DashboardView dashboardView;

    public DashboardController(BorderPane application) {
        this.application = application;
        this.dashboardView = new DashboardView(this);
    }

    public javafx.scene.Node createDashboard() {
        return dashboardView.createDashboard();
    }

    public void showDashboard() {
        application.setCenter(dashboardView.createDashboard());
    }

    public void showInvoices() {
        application.setCenter(dashboardView.createInvoicesPlaceholder());
    }

    public void showNewInvoice() {
        application.setCenter(dashboardView.createInvoiceForm());
    }

    public void showSimplePage(String title, String subtitle) {
        application.setCenter(dashboardView.createSimplePage(title, subtitle));
    }
}
