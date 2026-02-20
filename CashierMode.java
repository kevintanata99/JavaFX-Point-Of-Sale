import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.collections.ObservableList;

public class CashierMode {

    private VBox root;
    private TableView<Product> addedProductTable;
    private Label totalLabel;
    private Button checkoutButton;

    private ObservableList<Product> addedProductList;
    private ObservableList<Product> productList;

    public CashierMode(ObservableList<Product> addedProductList, ObservableList<Product> productList) {
        this.addedProductList = addedProductList;
        this.productList = productList;
        initializeComponents();
        layoutComponents();
        setupEventHandlers();
    }

    private void initializeComponents() {
        root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.setBackground(new Background(new BackgroundFill(Color.web("#3498db"), CornerRadii.EMPTY, Insets.EMPTY)));

        addedProductTable = new TableView<>();
        addedProductTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        addedProductTable.setStyle("-fx-background-color: white;");

        TableColumn<Product, String> nameColumn = new TableColumn<>("Product Name");
        nameColumn.setCellValueFactory(cellData -> cellData.getValue().nameProperty());

        TableColumn<Product, Double> priceColumn = new TableColumn<>("Price (IDR)");
        priceColumn.setCellValueFactory(cellData -> cellData.getValue().priceProperty().asObject());

        addedProductTable.getColumns().addAll(nameColumn, priceColumn);
        addedProductTable.setItems(addedProductList);

        totalLabel = new Label("Total: Rp0,00");
        totalLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: white; -fx-font-weight: bold;");

        checkoutButton = new Button("Checkout");
        checkoutButton.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white; -fx-font-size: 16px;");
    }

    private void layoutComponents() {
        VBox.setVgrow(addedProductTable, Priority.ALWAYS);

        // Label "List Keranjang"
        Label cartLabel = new Label("List Keranjang");
        cartLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: white; -fx-font-weight: bold;");

        VBox tableContainer = new VBox(cartLabel, addedProductTable);
        tableContainer.setAlignment(Pos.CENTER);

        StackPane totalPane = new StackPane(totalLabel);
        totalPane.setAlignment(Pos.CENTER);

        HBox buttonPane = new HBox(20, checkoutButton);
        buttonPane.setAlignment(Pos.CENTER);

        root.getChildren().addAll(tableContainer, totalPane, buttonPane);
    }

    private void setupEventHandlers() {
        checkoutButton.setOnAction(e -> checkout());
        addedProductTable.setOnMouseClicked(event -> removeProductFromCheckoutList());
    }

    private void checkout() {
        double total = addedProductList.stream().mapToDouble(Product::getPrice).sum();
        showAlert("Checkout", "Total Amount: " + formatCurrency(total));
        // Additional checkout logic can be added here (e.g., printing receipt)
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private String formatCurrency(double amount) {
        return String.format("Rp%,.2f", amount);
    }

    public VBox getRoot() {
        return root;
    }

    public void updateTotalLabel() {
        double total = addedProductList.stream().mapToDouble(Product::getPrice).sum();
        totalLabel.setText("Total: " + formatCurrency(total));
    }

    public void removeProductFromCheckoutList() {
        Product selectedProduct = addedProductTable.getSelectionModel().getSelectedItem();
        if (selectedProduct != null) {
            addedProductList.remove(selectedProduct);
            updateTotalLabel();
        }
    }
}
