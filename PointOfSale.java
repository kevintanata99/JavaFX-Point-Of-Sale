import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.*;
import java.text.NumberFormat;
import java.util.Locale;

public class PointOfSale {

    private VBox root;
    private TableView<Product> productTable;
    private TableView<Product> addedProductTable;
    private TextField productNameField;
    private TextField productPriceField;
    private Button addProductButton;
    private Button removeProductButton;
    private Button switchModeButton;
    private Label totalLabel;

    private ObservableList<Product> productList;
    private ObservableList<Product> addedProductList;

    private CashierMode cashierMode;

    private enum Mode {
        ADD_PRODUCT,
        CASHIER
    }

    private Mode currentMode = Mode.ADD_PRODUCT;

    public PointOfSale() {
        initializeComponents();
        layoutComponents();
        setupEventHandlers();
        loadProductData();
        initializeCashierMode();
        setMode(currentMode);
    }

    private void initializeComponents() {
        root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f0f0f0;");

        productList = FXCollections.observableArrayList();
        addedProductList = FXCollections.observableArrayList();

        productTable = new TableView<>();
        productTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        productTable.setStyle("-fx-background-color: white;");

        TableColumn<Product, String> nameColumn = new TableColumn<>("Product Name");
        nameColumn.setCellValueFactory(cellData -> cellData.getValue().nameProperty());

        TableColumn<Product, Double> priceColumn = new TableColumn<>("Price (IDR)");
        priceColumn.setCellValueFactory(cellData -> cellData.getValue().priceProperty().asObject());

        productTable.getColumns().addAll(nameColumn, priceColumn);
        productTable.setItems(productList);

        addedProductTable = new TableView<>();
        addedProductTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        addedProductTable.setStyle("-fx-background-color: white;");

        TableColumn<Product, String> addedNameColumn = new TableColumn<>("Product Name");
        addedNameColumn.setCellValueFactory(cellData -> cellData.getValue().nameProperty());

        TableColumn<Product, Double> addedPriceColumn = new TableColumn<>("Price (IDR)");
        addedPriceColumn.setCellValueFactory(cellData -> cellData.getValue().priceProperty().asObject());

        addedProductTable.getColumns().addAll(addedNameColumn, addedPriceColumn);
        addedProductTable.setItems(addedProductList);

        productNameField = new TextField();
        productNameField.setPromptText("Product Name");
        productNameField.setStyle("-fx-prompt-text-fill: #808080;");

        productPriceField = new TextField();
        productPriceField.setPromptText("Price");
        productPriceField.setStyle("-fx-prompt-text-fill: #808080;");

        addProductButton = new Button("Add Product");
        removeProductButton = new Button("Remove Product");
        switchModeButton = new Button("Switch to Cashier Mode");
        switchModeButton.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white;");

        totalLabel = new Label("Total: Rp0,00");
        totalLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #333333;");
    }

    private void layoutComponents() {
        HBox inputBox = new HBox(10);
        inputBox.getChildren().addAll(productNameField, productPriceField, addProductButton, removeProductButton, switchModeButton);

        VBox leftBox = new VBox(20, productTable, inputBox);
        leftBox.setAlignment(Pos.CENTER);

        VBox rightBox = new VBox(20, new Label("Added Products"), addedProductTable);
        rightBox.setAlignment(Pos.CENTER);

        HBox mainBox = new HBox(20, leftBox, rightBox);
        mainBox.setAlignment(Pos.CENTER);

        root.getChildren().addAll(mainBox, totalLabel);
    }

    private void setupEventHandlers() {
        addProductButton.setOnAction(e -> addProduct());
        removeProductButton.setOnAction(e -> removeProduct());
        switchModeButton.setOnAction(e -> switchMode());

        productTable.setOnMouseClicked(event -> {
            if (currentMode == Mode.CASHIER) {
                addProductToCheckoutList();
            }
        });

        addedProductTable.setOnMouseClicked(event -> {
            if (currentMode == Mode.CASHIER) {
                removeProductFromCheckoutList();
            }
        });
    }

    private void addProduct() {
        if (currentMode == Mode.ADD_PRODUCT) {
            String productName = productNameField.getText();
            String priceText = productPriceField.getText();

            if (!productName.isEmpty() && !priceText.isEmpty()) {
                try {
                    double price = Double.parseDouble(priceText);
                    Product product = new Product(productName, price);
                    productList.add(product);
                    updateTotalLabel();
                    clearInputFields();
                    saveProductToCSV(product);
                } catch (NumberFormatException ex) {
                    showAlert("Invalid Price", "Please enter a valid numeric price.");
                }
            } else {
                showAlert("Missing Information", "Please enter product name and price.");
            }
        } else if (currentMode == Mode.CASHIER) {
            // Switched to cashier mode, do nothing on addProduct
        }
    }

    private void removeProduct() {
        if (currentMode == Mode.CASHIER) {
            cashierMode.removeProductFromCheckoutList();
        } else {
            Product selectedProduct = productTable.getSelectionModel().getSelectedItem();
            if (selectedProduct != null) {
                productList.remove(selectedProduct);
                clearInputFields();
                saveProductData(); // Save updated product list after removing a product
            } else {
                showAlert("No Product Selected", "Please select a product to remove.");
            }
        }
    }



    private void switchMode() {
        if (currentMode == Mode.ADD_PRODUCT) {
            currentMode = Mode.CASHIER;
            switchModeButton.setText("Switch to Add Product Mode");
            setMode(currentMode);
        } else if (currentMode == Mode.CASHIER) {
            currentMode = Mode.ADD_PRODUCT;
            switchModeButton.setText("Switch to Cashier Mode");
            setMode(currentMode);
        }
    }

	private void setMode(Mode mode) {
		if (mode == Mode.ADD_PRODUCT) {
			root.getChildren().remove(cashierMode.getRoot());
			addedProductTable.setVisible(false); // Sembunyikan tabel produk yang ditambahkan
		} else if (mode == Mode.CASHIER) {
			root.getChildren().add(cashierMode.getRoot());
			addedProductList.clear(); // Clear the list when switching to cashier mode
			addedProductTable.setVisible(true); // Tampilkan kembali tabel produk yang ditambahkan
		}
	}


    private void initializeCashierMode() {
        cashierMode = new CashierMode(addedProductList, productList);
    }

    private void updateTotalLabel() {
        double total = addedProductList.stream().mapToDouble(Product::getPrice).sum();
        totalLabel.setText("Total: " + formatCurrency(total));
    }

    private void clearInputFields() {
        productNameField.clear();
        productPriceField.clear();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private String formatCurrency(double amount) {
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
        return currencyFormat.format(amount);
    }

    private void saveProductToCSV(Product product) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("products.csv", true))) {
            writer.write(product.getName() + "," + product.getPrice());
            writer.newLine();
        } catch (IOException e) {
            showAlert("Error", "Failed to save product data to file.");
        }
    }

    private void saveProductData() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("products.csv"))) {
            for (Product product : productList) {
                writer.write(product.getName() + "," + product.getPrice());
                writer.newLine();
            }
        } catch (IOException e) {
            showAlert("Error", "Failed to save product data to file.");
        }
    }

    private void addProductToCheckoutList() {
        Product selectedProduct = productTable.getSelectionModel().getSelectedItem();
        if (selectedProduct != null && !addedProductList.contains(selectedProduct)) {
            addedProductList.add(selectedProduct);
            cashierMode.updateTotalLabel(); // Memperbarui total di CashierMode
        }
    }

    private void removeProductFromCheckoutList() {
        cashierMode.removeProductFromCheckoutList();
    }

    private void loadProductData() {
        File file = new File("products.csv");
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length == 2) {
                        String productName = parts[0];
                        double price = Double.parseDouble(parts[1]);
                        Product product = new Product(productName, price);
                        productList.add(product);
                    }
                }
                updateTotalLabel();
            } catch (IOException | NumberFormatException e) {
                showAlert("Error", "Failed to load product data from file.");
            }
        }
    }

    public VBox getRoot() {
        return root;
    }

    public void saveProductDataOnExit() {
        saveProductData();
    }
}
