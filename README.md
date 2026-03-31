# JavaFX Dialog Demo

An interactive JavaFX application that demonstrates 30+ unique dialog examples across 6 categories, serving as a comprehensive reference for JavaFX dialog implementation.

![Java Version](https://img.shields.io/badge/Java-8%2B-blue.svg)
![JavaFX](https://img.shields.io/badge/JavaFX-17%2B-orange.svg)
![License](https://img.shields.io/badge/License-MIT-green.svg)
![Platform](https://img.shields.io/badge/Platform-Windows%20%7C%20Mac%20%7C%20Linux-lightgrey.svg)

## Overview

This educational application showcases every major type of JavaFX dialog through a clean, modern interface. Each button category contains 5 distinct dialog examples, providing developers with ready-to-use code patterns for common dialog scenarios. Perfect for students learning JavaFX or developers needing a quick reference for dialog implementation.

## Key Features

- **30+ Dialog Examples** covering all JavaFX dialog types
- **Modern UI Design** with gradients, hover effects, and smooth transitions
- **Two-Stage Navigation** with welcome screen and main application
- **Real-Time Validation** with dynamic button enabling/disabling
- **Thread-Safe Updates** using Platform.runLater()
- **Expandable Content** with detailed error information and stack traces
- **Custom Layouts** including forms, tables, and multi-step wizards
- **Live Search** with real-time filtering functionality

## Dialog Categories

| Category | Examples | Use Cases |
|----------|----------|-----------|
| **Information Dialogs** | Basic info, no-header, custom content, expandable details, icon styling | User notifications, system status, success messages |
| **Warning & Error** | Standard warnings, error messages, exception stack traces, custom buttons, critical errors | Validation alerts, error handling, system warnings |
| **Confirmation** | Basic confirmation, multi-choice, yes/no, checkbox integration, danger zone | Delete operations, save prompts, user decisions |
| **Input Dialogs** | Text input, choice selection, numeric input, multi-field forms, date picker | User registration, settings, data collection |
| **Custom Dialogs** | Login screen, progress bar, settings panel, about dialog, custom confirmations | Authentication, background tasks, configuration |
| **Advanced Dialogs** | Custom stage styling, expandable reports, TableView integration, wizard workflow, live search | Complex data entry, reports, multi-step processes |

## Quick Start

### Prerequisites
- **Java 8 or higher** (Java 11+ recommended)
- **JavaFX SDK** configured in your IDE or build path
- Basic understanding of Java programming

### Running from Command Line

```bash
# Compile the application
javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls Lab7DialogDemo.java

# Run the application
java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls Lab7DialogDemo
```

## IDE Setup Guides
# IntelliJ IDEA

1. Create a new Java project

2. Go to File → Project Structure → Libraries

3. Add JavaFX SDK (select the lib folder)

4. Go to Run → Edit Configurations

5. Add VM options: --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls

6. Run the Lab7DialogDemo class

## Eclipse

1. Create a new Java project

2 .Right-click project → Build Path → Configure Build Path

3. Add JavaFX SDK as an external JAR (select all JARs in lib folder)

4. Run → Run Configurations → Arguments

5. Add VM arguments: --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls

## VS Code

1. Install Java Extension Pack and JavaFX Extension

2. Create launch.json in .vscode folder

3. Add VM arguments in configuration

## Comprehensive Dialog Examples
# 1. Information Dialogs (5 Examples)

- Basic Information - Simple informational alert

- No Header Dialog - Minimalist information display

- Custom Content - Application status with formatting

- Expandable Details - System information with expandable section

- Icon Styling - Visual enhancement with custom icons

# 2. Warning & Error Dialogs (5 Examples)

- Disk Space Warning - Resource management alert

- Connection Error - Network failure notification

- Exception Stack Trace - Detailed error with expandable stack trace

- Custom Button Warning - Multi-choice warning dialog

- Critical System Error - Severe error with system details

# 3. Confirmation Dialogs (5 Examples)

- Delete Confirmation - Basic OK/Cancel confirmation

- Multi-Option - Three-choice action selector

- Yes/No Prompt - Save changes confirmation

- Checkbox Integration - Confirmation with remember preference

- Danger Zone - High-risk action confirmation

# 4. Input Dialogs (5 Examples)

- Text Input - Name entry with default value

- Choice Selection - Color picker from dropdown

- Numeric Input - Age validation with error handling

- Multi-Field Form - Complete registration form

- Date Selection - Calendar date picker dialog

# 5. Custom Dialogs (5 Examples)

- Login Screen - Username/password with validation

- Progress Tracker - Background operation with progress bar

- Settings Panel - Application preferences configuration

- About Dialog - Application information with styling

- Custom Confirmation - Branded confirmation dialog

# 6. Advanced Dialogs (5 Examples)

 -Utility Stage - Custom window styling demonstration

- Detailed Report - Expandable report viewer

- Table Viewer - User data in interactive table

- Wizard Workflow - Multi-step data collection

- Live Search - Real-time filtering list view

## Code Snippets
# Basic Alert

```bash
Alert alert = new Alert(Alert.AlertType.INFORMATION);
alert.setTitle("Information Dialog");
alert.setHeaderText("Basic Information");
alert.setContentText("This is a standard information dialog.");
alert.showAndWait();
```
# Custom Dialog with Form
```bash
Dialog<Pair<String, String>> dialog = new Dialog<>();
dialog.setTitle("Login");
dialog.setHeaderText("Please Log In");

ButtonType loginButton = new ButtonType("Login", ButtonData.OK_DONE);
dialog.getDialogPane().getButtonTypes().addAll(loginButton, ButtonType.CANCEL);

GridPane grid = new GridPane();
TextField username = new TextField();
PasswordField password = new PasswordField();

grid.add(new Label("Username:"), 0, 0);
grid.add(username, 1, 0);
grid.add(new Label("Password:"), 0, 1);
grid.add(password, 1, 1);

dialog.getDialogPane().setContent(grid);
```
# Progress Dialog with Threading
```bash
Dialog<Void> progressDialog = new Dialog<>();
progressDialog.setTitle("Processing");
progressDialog.setHeaderText("Please wait...");

ProgressBar progressBar = new ProgressBar();
Thread progressThread = new Thread(() -> {
    for (int i = 0; i <= 100; i++) {
        final int progress = i;
        Platform.runLater(() -> {
            progressBar.setProgress(progress / 100.0);
        });
        Thread.sleep(50);
    }
});
progressThread.start();
```

## UI Design Features

- Gradient Backgrounds - Linear gradients from #667eea to #764ba2

- Hover Effects - Smooth transitions and scaling on interactive elements

- Shadow Effects - Dropshadows for depth and visual hierarchy

- Responsive Layout - Grid-based button organization

- Typography - Clear hierarchy with font sizes 12px to 28px

- Color Coding - Category-based button colors for intuitive navigation

 ## Technical Implementation
| Concept | Implementation |
|----------|----------|
| Application Lifecycle | Stage management with multi-window navigation |
| Event Handling | Action listeners for button interactions |
| Property Binding | Text property listeners for validation |
| Threading | Platform.runLater() for UI thread safety |
| Collections | ObservableList for dynamic data binding |
| CSS Styling | Inline styles and hover effects |
| Layout Managers | VBox, HBox, GridPane, BorderPane | 

## Dialog Patterns Covered

- Modal dialogs with blocking showAndWait()

- Custom button types with ButtonData

- Expandable content sections

- Result converters for custom data types

- Optional pattern for result handling

- Real-time input validation

## Learning Path
# Beginner Level

- Understanding Alert types (INFO, WARNING, ERROR, CONFIRMATION)

- Basic dialog creation and display

- Handling simple OK/Cancel responses

# Intermediate Level

- Creating ChoiceDialog and TextInputDialog

- Custom button implementation

- Adding expandable content

- Basic validation patterns

# Advanced Level

- Custom Dialog creation with GridPane

- TableView integration in dialogs

- Multi-step wizard implementation

- Background threading with progress indicators

- Live filtering and search functionality

## Use Cases

- Educational Resource - Perfect for JavaFX courses and tutorials

- Code Reference - Quick lookup for dialog implementation patterns

- Template Library - Copy and adapt dialog code for production projects

- Demonstration Tool - Showcase JavaFX capabilities to clients

- Self-Learning - Interactive exploration of dialog features

## Technologies Used

- JavaFX - Rich client application framework

- Java 8+ - Lambda expressions and functional programming

- CSS - Modern styling and animations

- No external dependencies - Pure JavaFX implementation
