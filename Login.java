import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class Login {

    private VBox root;
    private TextField usernameField;
    private PasswordField passwordField;
    private Button loginButton;
    private Label statusLabel;

    private Runnable onLoginSuccess;

    public Login() {
        initializeComponents();
        layoutComponents();
        setupEventHandlers();
    }

    private void initializeComponents() {
        root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.getStyleClass().add("root");

        VBox centerBox = new VBox(20);
        centerBox.setAlignment(Pos.CENTER);

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.getStyleClass().add("grid");
        grid.setHgap(10);
        grid.setVgap(10);

        usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.getStyleClass().add("text-field");

        passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.getStyleClass().add("text-field");

        loginButton = new Button("Login");
        loginButton.getStyleClass().add("button");

        statusLabel = new Label();
        statusLabel.getStyleClass().add("label");

        // Menambahkan elemen ke grid
        grid.add(new Label("Username:"), 0, 0);
        grid.add(usernameField, 1, 0);
        grid.add(new Label("Password:"), 0, 1);
        grid.add(passwordField, 1, 1);

        // Menambahkan elemen ke centerBox
        centerBox.getChildren().addAll(grid, loginButton);

        // Menambahkan elemen ke root
        root.getChildren().addAll(centerBox, statusLabel);
    }

    private void layoutComponents() {
        // Kosong, karena kita sudah menambahkan elemen langsung ke dalam metode initializeComponents
    }

    private void setupEventHandlers() {
        loginButton.setOnAction(e -> handleLogin());
    }

    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (validateLogin(username, password)) {
            statusLabel.setText("Login successful");
            if (onLoginSuccess != null) {
                onLoginSuccess.run();
            }
        } else {
            statusLabel.setText("Invalid username or password");
        }
    }

    private boolean validateLogin(String username, String password) {
        String jdbcUrl = "jdbc:mysql://localhost:3306/posdb";
        String dbUsername = "root";
        String dbPassword = "";

        try (Connection connection = DriverManager.getConnection(jdbcUrl, dbUsername, dbPassword)) {
            String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, username);
                preparedStatement.setString(2, password);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    return resultSet.next(); // true if user exists, false otherwise
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public VBox getRoot() {
        return root;
    }

    public void setOnLoginSuccess(Runnable onLoginSuccess) {
        this.onLoginSuccess = onLoginSuccess;
    }
}