import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Pair;
import javafx.scene.Node;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Lab7DialogDemo extends Application {
    
    private Stage primaryStage;
    
    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        
        // Stage 1: Welcome Screen
        VBox stage1 = createStage1();
        Scene scene1 = new Scene(stage1, 600, 400);
        
        primaryStage.setTitle("Lab 7 - Dialog Demo");
        primaryStage.setScene(scene1);
        primaryStage.show();
    }
    
    private VBox createStage1() {
        VBox vbox = new VBox(20);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(30));
        vbox.setStyle("-fx-background: linear-gradient(from 0% 0% to 100% 100%, #667eea, #764ba2);");
        
        Label titleLabel = new Label("Welcome to Dialog Demo Application");
        titleLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: white; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 2);");
        
        Label subtitleLabel = new Label("Click the button below to explore different dialogs");
        subtitleLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: rgba(255,255,255,0.9);");
        
        Button proceedButton = new Button("Enter Application");
        proceedButton.setStyle("-fx-background-color: white; -fx-text-fill: #667eea; -fx-font-size: 16px; -fx-font-weight: bold; -fx-padding: 10px 30px; -fx-background-radius: 25px; -fx-cursor: hand; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);");
        proceedButton.setOnMouseEntered(e -> proceedButton.setStyle(proceedButton.getStyle() + "-fx-background-color: #f0f0f0;"));
        proceedButton.setOnMouseExited(e -> proceedButton.setStyle("-fx-background-color: white; -fx-text-fill: #667eea; -fx-font-size: 16px; -fx-font-weight: bold; -fx-padding: 10px 30px; -fx-background-radius: 25px; -fx-cursor: hand; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);"));
        proceedButton.setOnAction(e -> showStage2());
        
        vbox.getChildren().addAll(titleLabel, subtitleLabel, proceedButton);
        return vbox;
    }
    
    private void showStage2() {
        // Stage 2: Main Application with multiple buttons
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        // Header
        VBox header = createHeader();
        root.setTop(header);
        
        // Center - Grid of Buttons
        GridPane buttonGrid = createButtonGrid();
        root.setCenter(buttonGrid);
        
        // Footer
        HBox footer = createFooter();
        root.setBottom(footer);
        
        Scene scene2 = new Scene(root, 800, 600);
        
        Stage stage2 = new Stage();
        stage2.setTitle("Dialog Demo Application - Stage 2");
        stage2.setScene(scene2);
        stage2.show();
        
        primaryStage.close();
    }
    
    private VBox createHeader() {
        VBox header = new VBox(10);
        header.setPadding(new Insets(20));
        header.setAlignment(Pos.CENTER);
        header.setStyle("-fx-background-color: linear-gradient(to right, #667eea, #764ba2); -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);");
        
        Label appTitle = new Label("Interactive Dialog Demo");
        appTitle.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");
        
        Label description = new Label("Click any button below to see different types of JavaFX dialogs");
        description.setStyle("-fx-font-size: 14px; -fx-text-fill: rgba(255,255,255,0.9);");
        
        header.getChildren().addAll(appTitle, description);
        return header;
    }
    
    private GridPane createButtonGrid() {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setAlignment(Pos.CENTER);
        
        // Button 1: Information Dialogs
        Button infoButton = createStyledButton("📘 Information Dialogs", "#2196F3");
        infoButton.setOnAction(e -> showInformationDialogs());
        
        // Button 2: Warning & Error Dialogs
        Button warningButton = createStyledButton("⚠️ Warning & Error Dialogs", "#FF9800");
        warningButton.setOnAction(e -> showWarningErrorDialogs());
        
        // Button 3: Confirmation Dialogs
        Button confirmButton = createStyledButton("❓ Confirmation Dialogs", "#4CAF50");
        confirmButton.setOnAction(e -> showConfirmationDialogs());
        
        // Button 4: Input Dialogs
        Button inputButton = createStyledButton("📝 Input Dialogs", "#9C27B0");
        inputButton.setOnAction(e -> showInputDialogs());
        
        // Button 5: Custom Dialogs
        Button customButton = createStyledButton("🎨 Custom Dialogs", "#E91E63");
        customButton.setOnAction(e -> showCustomDialogs());
        
        // Button 6: Advanced Dialogs
        Button advancedButton = createStyledButton("🔧 Advanced Dialogs", "#607D8B");
        advancedButton.setOnAction(e -> showAdvancedDialogs());
        
        // Arrange buttons in grid (2 rows, 3 columns)
        grid.add(infoButton, 0, 0);
        grid.add(warningButton, 1, 0);
        grid.add(confirmButton, 2, 0);
        grid.add(inputButton, 0, 1);
        grid.add(customButton, 1, 1);
        grid.add(advancedButton, 2, 1);
        
        return grid;
    }
    
    private Button createStyledButton(String text, String color) {
        Button button = new Button(text);
        button.setStyle(
            "-fx-font-size: 14px; " +
            "-fx-font-weight: bold; " +
            "-fx-padding: 12px 20px; " +
            "-fx-background-color: " + color + "; " +
            "-fx-text-fill: white; " +
            "-fx-background-radius: 8px; " +
            "-fx-cursor: hand;"
        );
        button.setPrefWidth(200);
        button.setPrefHeight(80);
        
        // Hover effect
        button.setOnMouseEntered(e -> 
            button.setStyle(button.getStyle() + "-fx-opacity: 0.9; -fx-scale-x: 1.02; -fx-scale-y: 1.02;")
        );
        button.setOnMouseExited(e -> 
            button.setStyle(button.getStyle().replace("-fx-opacity: 0.9; -fx-scale-x: 1.02; -fx-scale-y: 1.02;", ""))
        );
        
        return button;
    }
    
    private HBox createFooter() {
        HBox footer = new HBox(10);
        footer.setPadding(new Insets(15));
        footer.setAlignment(Pos.CENTER);
        footer.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e0e0e0; -fx-border-width: 1px 0 0 0;");
        
        Label statusLabel = new Label("Ready to demonstrate 5+ dialogs per button");
        statusLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #666;");
        
        footer.getChildren().add(statusLabel);
        return footer;
    }
    
    // ============ Dialog Methods ============
    
    // Button 1: Information Dialogs
    private void showInformationDialogs() {
        // Dialog 1: Basic Information
        Alert infoAlert = new Alert(Alert.AlertType.INFORMATION);
        infoAlert.setTitle("Information Dialog");
        infoAlert.setHeaderText("Basic Information");
        infoAlert.setContentText("This is a standard information dialog.");
        infoAlert.showAndWait();
        
        // Dialog 2: Without Header
        Alert noHeaderAlert = new Alert(Alert.AlertType.INFORMATION);
        noHeaderAlert.setTitle("Information Dialog");
        noHeaderAlert.setHeaderText(null);
        noHeaderAlert.setContentText("This dialog has no header text.");
        noHeaderAlert.showAndWait();
        
        // Dialog 3: With Custom Content
        Alert customInfoAlert = new Alert(Alert.AlertType.INFORMATION);
        customInfoAlert.setTitle("Detailed Information");
        customInfoAlert.setHeaderText("Application Status");
        customInfoAlert.setContentText("All systems are operational.\nLast update: Today at 10:30 AM");
        customInfoAlert.showAndWait();
        
        // Dialog 4: Information with Details
        Alert detailedAlert = new Alert(Alert.AlertType.INFORMATION);
        detailedAlert.setTitle("System Information");
        detailedAlert.setHeaderText("System Details");
        detailedAlert.setContentText("Java Version: " + System.getProperty("java.version"));
        
        TextArea detailsArea = new TextArea(
            "OS: " + System.getProperty("os.name") + "\n" +
            "User: " + System.getProperty("user.name") + "\n" +
            "Working Directory: " + System.getProperty("user.dir")
        );
        detailsArea.setEditable(false);
        detailsArea.setMaxHeight(150);
        detailedAlert.getDialogPane().setExpandableContent(detailsArea);
        detailedAlert.showAndWait();
        
        // Dialog 5: Information with Icon
        Alert graphicAlert = new Alert(Alert.AlertType.INFORMATION);
        graphicAlert.setTitle("Information with Icon");
        graphicAlert.setHeaderText("Success!");
        graphicAlert.setContentText("Operation completed successfully.");
        graphicAlert.showAndWait();
    }
    
    // Button 2: Warning & Error Dialogs
    private void showWarningErrorDialogs() {
        // Dialog 1: Warning
        Alert warningAlert = new Alert(Alert.AlertType.WARNING);
        warningAlert.setTitle("Warning Dialog");
        warningAlert.setHeaderText("Disk Space Low");
        warningAlert.setContentText("Your disk space is running low. Please free up at least 1GB of space.");
        warningAlert.showAndWait();
        
        // Dialog 2: Error
        Alert errorAlert = new Alert(Alert.AlertType.ERROR);
        errorAlert.setTitle("Error Dialog");
        errorAlert.setHeaderText("Connection Failed");
        errorAlert.setContentText("Unable to connect to the database. Please check your network connection.");
        errorAlert.showAndWait();
        
        // Dialog 3: Exception Dialog with Stack Trace
        Alert exceptionAlert = new Alert(Alert.AlertType.ERROR);
        exceptionAlert.setTitle("Exception Dialog");
        exceptionAlert.setHeaderText("Application Error");
        exceptionAlert.setContentText("An unexpected error occurred while processing your request.");
        
        Exception ex = new NullPointerException("Attempted to access a null reference");
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        ex.printStackTrace(pw);
        
        Label label = new Label("Exception Stack Trace:");
        TextArea textArea = new TextArea(sw.toString());
        textArea.setEditable(false);
        textArea.setWrapText(true);
        textArea.setMaxHeight(200);
        
        GridPane expContent = new GridPane();
        expContent.add(label, 0, 0);
        expContent.add(textArea, 0, 1);
        
        exceptionAlert.getDialogPane().setExpandableContent(expContent);
        exceptionAlert.showAndWait();
        
        // Dialog 4: Warning with Custom Buttons
        Alert customWarning = new Alert(Alert.AlertType.WARNING);
        customWarning.setTitle("Confirmation Required");
        customWarning.setHeaderText("Unsaved Changes");
        customWarning.setContentText("You have unsaved changes. Do you want to save before exiting?");
        
        ButtonType saveButton = new ButtonType("Save");
        ButtonType discardButton = new ButtonType("Discard");
        ButtonType cancelButton = new ButtonType("Cancel", ButtonData.CANCEL_CLOSE);
        customWarning.getButtonTypes().setAll(saveButton, discardButton, cancelButton);
        customWarning.showAndWait();
        
        // Dialog 5: Critical Error
        Alert criticalAlert = new Alert(Alert.AlertType.ERROR);
        criticalAlert.setTitle("Critical Error");
        criticalAlert.setHeaderText("System Failure");
        criticalAlert.setContentText("A critical system error has occurred. The application may become unstable.");
        
        TextArea errorDetails = new TextArea(
            "Error Code: 0xFFFFFFFF\n" +
            "Memory: " + Runtime.getRuntime().freeMemory() + " bytes free\n" +
            "Please restart the application immediately."
        );
        errorDetails.setEditable(false);
        criticalAlert.getDialogPane().setExpandableContent(errorDetails);
        criticalAlert.showAndWait();
    }
    
    // Button 3: Confirmation Dialogs
    private void showConfirmationDialogs() {
        // Dialog 1: Basic Confirmation
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Confirmation");
        confirmAlert.setHeaderText("Delete Item");
        confirmAlert.setContentText("Are you sure you want to delete this item?");
        Optional<ButtonType> result = confirmAlert.showAndWait();
        
        if (result.isPresent() && result.get() == ButtonType.OK) {
            showInfo("Item deleted successfully!");
        }
        
        // Dialog 2: Custom Actions
        Alert customConfirm = new Alert(Alert.AlertType.CONFIRMATION);
        customConfirm.setTitle("Choose Action");
        customConfirm.setHeaderText("What would you like to do?");
        customConfirm.setContentText("Please select an option:");
        
        ButtonType optionA = new ButtonType("Option A");
        ButtonType optionB = new ButtonType("Option B");
        ButtonType optionC = new ButtonType("Option C");
        ButtonType cancel = new ButtonType("Cancel", ButtonData.CANCEL_CLOSE);
        
        customConfirm.getButtonTypes().setAll(optionA, optionB, optionC, cancel);
        
        Optional<ButtonType> choice = customConfirm.showAndWait();
        if (choice.isPresent()) {
            if (choice.get() == optionA) {
                showInfo("You selected Option A");
            } else if (choice.get() == optionB) {
                showInfo("You selected Option B");
            } else if (choice.get() == optionC) {
                showInfo("You selected Option C");
            }
        }
        
        // Dialog 3: Yes/No Confirmation
        Alert yesNoAlert = new Alert(Alert.AlertType.CONFIRMATION);
        yesNoAlert.setTitle("Save Changes");
        yesNoAlert.setHeaderText("Save your work?");
        yesNoAlert.setContentText("Do you want to save your changes before closing?");
        
        ButtonType yesButton = new ButtonType("Yes", ButtonData.YES);
        ButtonType noButton = new ButtonType("No", ButtonData.NO);
        yesNoAlert.getButtonTypes().setAll(yesButton, noButton);
        
        Optional<ButtonType> saveChoice = yesNoAlert.showAndWait();
        if (saveChoice.isPresent() && saveChoice.get() == yesButton) {
            showInfo("Changes saved successfully!");
        }
        
        // Dialog 4: Multiple Choice with Checkbox
        Alert checkboxAlert = new Alert(Alert.AlertType.CONFIRMATION);
        checkboxAlert.setTitle("Settings");
        checkboxAlert.setHeaderText("Configure Options");
        
        CheckBox rememberChoice = new CheckBox("Remember my choice");
        checkboxAlert.getDialogPane().setContent(rememberChoice);
        checkboxAlert.setContentText("Do you want to enable notifications?");
        
        Optional<ButtonType> notificationChoice = checkboxAlert.showAndWait();
        if (notificationChoice.isPresent() && notificationChoice.get() == ButtonType.OK) {
            showInfo("Notifications: " + (rememberChoice.isSelected() ? "Enabled and remembered" : "Enabled"));
        }
        
        // Dialog 5: Danger Confirmation
        Alert dangerAlert = new Alert(Alert.AlertType.CONFIRMATION);
        dangerAlert.setTitle("Danger Zone");
        dangerAlert.setHeaderText("⚠️ DELETE ALL DATA ⚠️");
        dangerAlert.setContentText("This action cannot be undone. Are you absolutely sure?");
        
        ButtonType deleteButton = new ButtonType("Delete Everything", ButtonData.OK_DONE);
        ButtonType cancelDelete = new ButtonType("Cancel", ButtonData.CANCEL_CLOSE);
        dangerAlert.getButtonTypes().setAll(deleteButton, cancelDelete);
        
        Optional<ButtonType> deleteChoice = dangerAlert.showAndWait();
        if (deleteChoice.isPresent() && deleteChoice.get() == deleteButton) {
            showWarning("Data deletion confirmed! (Demo only)");
        }
    }
    
    // Button 4: Input Dialogs
    private void showInputDialogs() {
        // Dialog 1: Text Input
        TextInputDialog textDialog = new TextInputDialog("John Doe");
        textDialog.setTitle("Text Input");
        textDialog.setHeaderText("Enter Your Name");
        textDialog.setContentText("Please enter your full name:");
        
        Optional<String> nameResult = textDialog.showAndWait();
        nameResult.ifPresent(name -> showInfo("Hello, " + name + "!"));
        
        // Dialog 2: Choice Dialog
        List<String> colors = Arrays.asList("Red", "Green", "Blue", "Yellow", "Purple");
        ChoiceDialog<String> choiceDialog = new ChoiceDialog<>("Red", colors);
        choiceDialog.setTitle("Choice Dialog");
        choiceDialog.setHeaderText("Choose a Color");
        choiceDialog.setContentText("Select your favorite color:");
        
        Optional<String> colorResult = choiceDialog.showAndWait();
        colorResult.ifPresent(color -> showInfo("You chose " + color));
        
        // Dialog 3: Numeric Input
        TextInputDialog numberDialog = new TextInputDialog("25");
        numberDialog.setTitle("Age Input");
        numberDialog.setHeaderText("Enter Your Age");
        numberDialog.setContentText("Please enter your age:");
        
        Optional<String> ageResult = numberDialog.showAndWait();
        ageResult.ifPresent(age -> {
            try {
                int ageNum = Integer.parseInt(age);
                showInfo("You are " + ageNum + " years old");
            } catch (NumberFormatException e) {
                showError("Please enter a valid number");
            }
        });
        
        // Dialog 4: Multi-field Input using GridPane
        Dialog<Pair<String, String>> multiDialog = new Dialog<>();
        multiDialog.setTitle("User Registration");
        multiDialog.setHeaderText("Register New User");
        
        ButtonType registerButton = new ButtonType("Register", ButtonData.OK_DONE);
        multiDialog.getDialogPane().getButtonTypes().addAll(registerButton, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
        
        TextField username = new TextField();
        username.setPromptText("Username");
        PasswordField password = new PasswordField();
        password.setPromptText("Password");
        TextField email = new TextField();
        email.setPromptText("Email");
        
        grid.add(new Label("Username:"), 0, 0);
        grid.add(username, 1, 0);
        grid.add(new Label("Password:"), 0, 1);
        grid.add(password, 1, 1);
        grid.add(new Label("Email:"), 0, 2);
        grid.add(email, 1, 2);
        
        multiDialog.getDialogPane().setContent(grid);
        
        Node registerBtn = multiDialog.getDialogPane().lookupButton(registerButton);
        registerBtn.setDisable(true);
        
        username.textProperty().addListener((obs, old, newVal) -> {
            registerBtn.setDisable(newVal.trim().isEmpty());
        });
        
        multiDialog.setResultConverter(dialogButton -> {
            if (dialogButton == registerButton) {
                return new Pair<>(username.getText(), password.getText());
            }
            return null;
        });
        
        Optional<Pair<String, String>> registerResult = multiDialog.showAndWait();
        registerResult.ifPresent(data -> 
            showInfo("Welcome " + data.getKey() + "!\nRegistration successful!")
        );
        
        // Dialog 5: Date Picker in Dialog
        Dialog<LocalDate> dateDialog = new Dialog<>();
        dateDialog.setTitle("Date Selection");
        dateDialog.setHeaderText("Select a Date");
        
        ButtonType selectButton = new ButtonType("Select", ButtonData.OK_DONE);
        dateDialog.getDialogPane().getButtonTypes().addAll(selectButton, ButtonType.CANCEL);
        
        DatePicker datePicker = new DatePicker(LocalDate.now());
        dateDialog.getDialogPane().setContent(datePicker);
        
        dateDialog.setResultConverter(dialogButton -> {
            if (dialogButton == selectButton) {
                return datePicker.getValue();
            }
            return null;
        });
        
        Optional<LocalDate> dateResult = dateDialog.showAndWait();
        dateResult.ifPresent(date -> 
            showInfo("Selected date: " + date.format(DateTimeFormatter.ofPattern("MMMM dd, yyyy")))
        );
    }
    
    // Button 5: Custom Dialogs
    private void showCustomDialogs() {
        // Dialog 1: Login Dialog
        Dialog<Pair<String, String>> loginDialog = new Dialog<>();
        loginDialog.setTitle("Login");
        loginDialog.setHeaderText("Please Log In");
        
        ButtonType loginButton = new ButtonType("Login", ButtonData.OK_DONE);
        loginDialog.getDialogPane().getButtonTypes().addAll(loginButton, ButtonType.CANCEL);
        
        GridPane loginGrid = new GridPane();
        loginGrid.setHgap(10);
        loginGrid.setVgap(10);
        loginGrid.setPadding(new Insets(20, 150, 10, 10));
        
        TextField loginUsername = new TextField();
        loginUsername.setPromptText("Username");
        PasswordField loginPassword = new PasswordField();
        loginPassword.setPromptText("Password");
        
        loginGrid.add(new Label("Username:"), 0, 0);
        loginGrid.add(loginUsername, 1, 0);
        loginGrid.add(new Label("Password:"), 0, 1);
        loginGrid.add(loginPassword, 1, 1);
        
        loginDialog.getDialogPane().setContent(loginGrid);
        
        Node loginBtn = loginDialog.getDialogPane().lookupButton(loginButton);
        loginBtn.setDisable(true);
        
        loginUsername.textProperty().addListener((obs, old, newVal) -> {
            loginBtn.setDisable(newVal.trim().isEmpty());
        });
        
        loginDialog.setResultConverter(dialogButton -> {
            if (dialogButton == loginButton) {
                return new Pair<>(loginUsername.getText(), loginPassword.getText());
            }
            return null;
        });
        
        Optional<Pair<String, String>> loginResult = loginDialog.showAndWait();
        loginResult.ifPresent(creds -> 
            showInfo("Welcome " + creds.getKey() + "!")
        );
        
        // Dialog 2: Progress Dialog
        Dialog<Void> progressDialog = new Dialog<>();
        progressDialog.setTitle("Processing");
        progressDialog.setHeaderText("Please wait...");
        progressDialog.getDialogPane().getButtonTypes().add(ButtonType.CANCEL);
        
        VBox progressBox = new VBox(10);
        progressBox.setPadding(new Insets(20));
        progressBox.setAlignment(Pos.CENTER);
        
        ProgressBar progressBar = new ProgressBar();
        progressBar.setPrefWidth(300);
        Label progressLabel = new Label("Loading...");
        
        progressBox.getChildren().addAll(progressBar, progressLabel);
        progressDialog.getDialogPane().setContent(progressBox);
        
        Thread progressThread = new Thread(() -> {
            for (int i = 0; i <= 100; i++) {
                final int progress = i;
                Platform.runLater(() -> {
                    progressBar.setProgress(progress / 100.0);
                    progressLabel.setText("Progress: " + progress + "%");
                });
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    break;
                }
            }
            Platform.runLater(() -> {
                progressDialog.close();
                showInfo("Operation completed successfully!");
            });
        });
        progressThread.start();
        
        progressDialog.showAndWait();
        
        // Dialog 3: Settings Dialog
        Dialog<Boolean> settingsDialog = new Dialog<>();
        settingsDialog.setTitle("Settings");
        settingsDialog.setHeaderText("Application Settings");
        
        ButtonType saveSettings = new ButtonType("Save", ButtonData.OK_DONE);
        settingsDialog.getDialogPane().getButtonTypes().addAll(saveSettings, ButtonType.CANCEL);
        
        VBox settingsBox = new VBox(10);
        settingsBox.setPadding(new Insets(20));
        
        CheckBox autoSave = new CheckBox("Enable Auto-Save");
        CheckBox notifications = new CheckBox("Enable Notifications");
        ComboBox<String> themeCombo = new ComboBox<>();
        themeCombo.getItems().addAll("Light", "Dark", "System Default");
        themeCombo.setValue("Light");
        
        settingsBox.getChildren().addAll(
            new Label("General Settings:"),
            autoSave,
            notifications,
            new Label("Theme:"),
            themeCombo
        );
        
        settingsDialog.getDialogPane().setContent(settingsBox);
        
        settingsDialog.setResultConverter(dialogButton -> {
            if (dialogButton == saveSettings) {
                return true;
            }
            return null;
        });
        
        Optional<Boolean> settingsResult = settingsDialog.showAndWait();
        if (settingsResult.isPresent() && settingsResult.get()) {
            showInfo("Settings saved!\nAuto-save: " + autoSave.isSelected() + 
                    "\nNotifications: " + notifications.isSelected() +
                    "\nTheme: " + themeCombo.getValue());
        }
        
        // Dialog 4: About Dialog with Custom Styling
        Dialog<Void> aboutDialog = new Dialog<>();
        aboutDialog.setTitle("About");
        aboutDialog.setHeaderText("Dialog Demo Application");
        aboutDialog.getDialogPane().getButtonTypes().add(ButtonType.OK);
        
        VBox aboutBox = new VBox(15);
        aboutBox.setPadding(new Insets(20));
        aboutBox.setAlignment(Pos.CENTER);
        
        Label appName = new Label("Dialog Demo Application");
        appName.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        Label version = new Label("Version 1.0");
        Label author = new Label("Created for Lab 7");
        Label description = new Label("A comprehensive demonstration of JavaFX dialogs");
        description.setWrapText(true);
        
        aboutBox.getChildren().addAll(appName, version, author, description);
        aboutDialog.getDialogPane().setContent(aboutBox);
        
        aboutDialog.showAndWait();
        
        // Dialog 5: Confirmation with Custom Layout
        Dialog<ButtonType> customConfirmDialog = new Dialog<>();
        customConfirmDialog.setTitle("Custom Confirmation");
        customConfirmDialog.setHeaderText("Are you ready to proceed?");
        
        ButtonType proceedBtn = new ButtonType("Proceed", ButtonData.OK_DONE);
        ButtonType laterBtn = new ButtonType("Later", ButtonData.CANCEL_CLOSE);
        customConfirmDialog.getDialogPane().getButtonTypes().addAll(proceedBtn, laterBtn);
        
        VBox customBox = new VBox(10);
        customBox.setPadding(new Insets(20));
        
        Label message = new Label("This action will start the process.");
        CheckBox dontShowAgain = new CheckBox("Don't show this again");
        
        customBox.getChildren().addAll(message, dontShowAgain);
        customConfirmDialog.getDialogPane().setContent(customBox);
        
        Optional<ButtonType> customResult = customConfirmDialog.showAndWait();
        if (customResult.isPresent() && customResult.get() == proceedBtn) {
            showInfo("Proceeding with action...");
            if (dontShowAgain.isSelected()) {
                showInfo("You won't see this confirmation again.");
            }
        }
    }
    
    // Button 6: Advanced Dialogs
    private void showAdvancedDialogs() {
        // Dialog 1: Dialog with Custom Icon and StageStyle
        Dialog<Void> customStyleDialog = new Dialog<>();
        customStyleDialog.setTitle("Custom Styled Dialog");
        customStyleDialog.initStyle(StageStyle.UTILITY);
        customStyleDialog.getDialogPane().getButtonTypes().add(ButtonType.OK);
        
        VBox styleBox = new VBox(10);
        styleBox.setPadding(new Insets(20));
        styleBox.setAlignment(Pos.CENTER);
        
        Label styleLabel = new Label("This dialog uses UTILITY stage style");
        styleLabel.setWrapText(true);
        styleBox.getChildren().add(styleLabel);
        
        customStyleDialog.getDialogPane().setContent(styleBox);
        customStyleDialog.showAndWait();
        
        // Dialog 2: Expandable Content Dialog
        Alert expandableAlert = new Alert(Alert.AlertType.INFORMATION);
        expandableAlert.setTitle("Detailed Report");
        expandableAlert.setHeaderText("Operation Report");
        expandableAlert.setContentText("The operation completed with some warnings.");
        
        TextArea reportArea = new TextArea(
            "Operation: Data Backup\n" +
            "Status: Completed with warnings\n" +
            "Warnings: 3 items could not be backed up\n" +
            "Time: " + LocalDateTime.now() + "\n" +
            "Location: /backup/2024/\n" +
            "Size: 2.3 GB\n" +
            "Duration: 5 minutes"
        );
        reportArea.setEditable(false);
        reportArea.setPrefHeight(200);
        
        expandableAlert.getDialogPane().setExpandableContent(reportArea);
        expandableAlert.showAndWait();
        
        // Dialog 3: TableView in Dialog - Fixed to avoid generic array warning
        Dialog<Void> tableDialog = new Dialog<>();
        tableDialog.setTitle("Data Viewer");
        tableDialog.setHeaderText("User Data");
        tableDialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);
        
        TableView<User> tableView = new TableView<>();
        
        // Create columns separately
        TableColumn<User, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        
        TableColumn<User, Integer> ageCol = new TableColumn<>("Age");
        ageCol.setCellValueFactory(new PropertyValueFactory<>("age"));
        
        TableColumn<User, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
        
        // Add columns individually instead of using varargs
        tableView.getColumns().add(nameCol);
        tableView.getColumns().add(ageCol);
        tableView.getColumns().add(emailCol);
        
        ObservableList<User> users = FXCollections.observableArrayList(
            new User("Alice Johnson", 28, "alice@example.com"),
            new User("Bob Smith", 34, "bob@example.com"),
            new User("Carol Davis", 42, "carol@example.com")
        );
        tableView.setItems(users);
        tableView.setPrefHeight(300);
        
        tableDialog.getDialogPane().setContent(tableView);
        tableDialog.showAndWait();
        
        // Dialog 4: Wizard-style Dialog
        Dialog<String> wizardDialog = new Dialog<>();
        wizardDialog.setTitle("Wizard");
        wizardDialog.setHeaderText("Step 1 of 3");
        
        ButtonType nextButton = new ButtonType("Next", ButtonData.NEXT_FORWARD);
        ButtonType cancelWizard = new ButtonType("Cancel", ButtonData.CANCEL_CLOSE);
        wizardDialog.getDialogPane().getButtonTypes().addAll(nextButton, cancelWizard);
        
        VBox wizardContent = new VBox(10);
        wizardContent.setPadding(new Insets(20));
        TextField step1Input = new TextField();
        step1Input.setPromptText("Enter your name");
        wizardContent.getChildren().addAll(new Label("Please enter your name:"), step1Input);
        
        wizardDialog.getDialogPane().setContent(wizardContent);
        
        Node nextBtn = wizardDialog.getDialogPane().lookupButton(nextButton);
        nextBtn.setDisable(true);
        
        step1Input.textProperty().addListener((obs, old, newVal) -> {
            nextBtn.setDisable(newVal.trim().isEmpty());
        });
        
        wizardDialog.setResultConverter(dialogButton -> {
            if (dialogButton == nextButton) {
                return step1Input.getText();
            }
            return null;
        });
        
        Optional<String> wizardResult = wizardDialog.showAndWait();
        wizardResult.ifPresent(name -> showInfo("Welcome, " + name + "! Wizard completed."));
        
        // Dialog 5: Search Dialog with Live Filtering
        Dialog<String> searchDialog = new Dialog<>();
        searchDialog.setTitle("Search");
        searchDialog.setHeaderText("Search Items");
        searchDialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        
        VBox searchBox = new VBox(10);
        searchBox.setPadding(new Insets(20));
        
        TextField searchField = new TextField();
        searchField.setPromptText("Type to search...");
        
        ListView<String> resultsList = new ListView<>();
        ObservableList<String> allItems = FXCollections.observableArrayList(
            "Apple", "Apricot", "Banana", "Blueberry", "Cherry", 
            "Grape", "Orange", "Peach", "Pear", "Strawberry"
        );
        resultsList.setItems(allItems);
        
        searchField.textProperty().addListener((obs, old, newVal) -> {
            if (newVal.isEmpty()) {
                resultsList.setItems(allItems);
            } else {
                ObservableList<String> filtered = FXCollections.observableArrayList();
                for (String item : allItems) {
                    if (item.toLowerCase().contains(newVal.toLowerCase())) {
                        filtered.add(item);
                    }
                }
                resultsList.setItems(filtered);
            }
        });
        
        searchBox.getChildren().addAll(searchField, resultsList);
        searchDialog.getDialogPane().setContent(searchBox);
        
        searchDialog.setResultConverter(dialogButton -> {
            if (dialogButton == ButtonType.OK) {
                return resultsList.getSelectionModel().getSelectedItem();
            }
            return null;
        });
        
        Optional<String> searchResult = searchDialog.showAndWait();
        searchResult.ifPresent(selected -> showInfo("Selected: " + selected));
    }
    
    // Helper methods for showing simple alerts
    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private void showWarning(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    // Inner class for TableView demo
    public static class User {
        private final String name;
        private final int age;
        private final String email;
        
        public User(String name, int age, String email) {
            this.name = name;
            this.age = age;
            this.email = email;
        }
        
        public String getName() { return name; }
        public int getAge() { return age; }
        public String getEmail() { return email; }
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}