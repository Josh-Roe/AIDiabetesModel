package org.openjfx;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.text.DecimalFormat;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Rectangle2D;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @SuppressWarnings("exports")
    @Override
    public void start(Stage stage) throws Exception {
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        double height = screenBounds.getHeight();
        double width = screenBounds.getWidth();
        Group root = new Group();
        Scene scene = new Scene(root, Color.rgb(30, 30, 30));

        DecimalFormat df = new DecimalFormat("#.###");
        df.setRoundingMode(RoundingMode.CEILING);

        DecimalFormat df2 = new DecimalFormat("#.##");
        df2.setRoundingMode(RoundingMode.CEILING);

        String imagePath = "/org/openjfx/TSA.png";
        java.net.URL imageUrl = getClass().getResource(imagePath);

        Image icon = new Image(imageUrl.toExternalForm());
        stage.getIcons().add(icon); // Set the icon for the application window

        String loadPath = "/org/openjfx/loading.gif";
        java.net.URL loadUrl = getClass().getResource(loadPath);

        Image load = new Image(loadUrl.toExternalForm());
        ImageView loading = new ImageView(load);
        loading.setLayoutX(-20);
        loading.setLayoutY(520);
        loading.setFitWidth(200);
        loading.setPreserveRatio(true);
        loading.setVisible(false);

        stage.setScene(scene);
        stage.setTitle("AI Diabetes Detector");
        stage.setWidth(width * 0.8);
        stage.setHeight(height * 0.8);
        stage.setFullScreenExitHint("");

        ObservableList<String> genders = FXCollections.observableArrayList("Male", "Female");
        ObservableList<String> yesNoOptions = FXCollections.observableArrayList("Yes", "No");

        ComboBox<String> genderBox = new ComboBox<>(genders);
        ComboBox<String> hypertensionBox = new ComboBox<>(yesNoOptions);
        ComboBox<String> smokingBox = new ComboBox<>(yesNoOptions);
        ComboBox<String> heartDiseaseBox = new ComboBox<>(yesNoOptions);

        Label label1 = new Label("Age:");
        Label label2 = new Label("Sex:");
        Label label3 = new Label("Height:");
        Label label4 = new Label("Weight (lbs):");
        Label label5 = new Label("Systolic Blood Pressure (mmHg):");
        Label label6 = new Label("Diastolic Blood Pressure (mmHg):");
        Label label7 = new Label("Had/Has Hypertension:");
        Label label8 = new Label("Had/Has Smoked:");
        Label label9 = new Label("Had/Has Heart Disease:");

        Text credits = new Text("@Brett Moody Software Development");

        Label ft = new Label("ft");
        Label in = new Label("in");

        Font labelFont = new Font("Verdana", 20);
        Color labelColor = Color.WHITE;
        label1.setFont(labelFont);
        label1.setTextFill(labelColor);
        label2.setFont(labelFont);
        label2.setTextFill(labelColor);
        label3.setFont(labelFont);
        label3.setTextFill(labelColor);
        label4.setFont(labelFont);
        label4.setTextFill(labelColor);
        label5.setFont(labelFont);
        label5.setTextFill(labelColor);
        label6.setFont(labelFont);
        label6.setTextFill(labelColor);
        label7.setFont(labelFont);
        label7.setTextFill(labelColor);
        label8.setFont(labelFont);
        label8.setTextFill(labelColor);
        label9.setFont(labelFont);
        label9.setTextFill(labelColor);
        ft.setFont(labelFont);
        ft.setTextFill(labelColor);
        in.setFont(labelFont);
        in.setTextFill(labelColor);

        TextField ageField = new TextField();
        ageField.setPrefWidth(50);
        TextField feetField = new TextField();
        feetField.setPrefWidth(50);
        TextField inchField = new TextField();
        inchField.setPrefWidth(50);
        TextField weightField = new TextField();
        weightField.setPrefWidth(75);
        TextField sysBloodPressureField = new TextField();
        sysBloodPressureField.setPrefWidth(75);
        TextField diasBloodPressureField = new TextField();
        diasBloodPressureField.setPrefWidth(75);

        HBox hbox1 = new HBox(10, label1, ageField);
        HBox hbox2 = new HBox(10, label2, genderBox);
        HBox hbox3 = new HBox(10, label3, feetField, ft, inchField, in);
        HBox hbox4 = new HBox(10, label4, weightField);
        HBox hbox5 = new HBox(10, label5, sysBloodPressureField);
        HBox hbox6 = new HBox(10, label6, diasBloodPressureField);
        HBox hbox7 = new HBox(10, label7, hypertensionBox);
        HBox hbox8 = new HBox(10, label8, smokingBox);
        HBox hbox9 = new HBox(10, label9, heartDiseaseBox);

        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(25, 5, 5, 50));
        vbox.getChildren().addAll(hbox1, hbox2, hbox3, hbox4, hbox5, hbox6, hbox7, hbox8, hbox9);
        vbox.setLayoutY(180);

        Button enter = new Button("Get Results");
        enter.setLayoutX(50);
        enter.setLayoutY(530);
        enter.setPrefWidth(100);
        enter.setPrefHeight(30);

        Button getData = new Button("Get Data");
        getData.setLayoutX(490);
        getData.setLayoutY(360);
        getData.setPrefWidth(100);
        getData.setPrefHeight(30);

        Text results = new Text();
        results.setFont(labelFont);
        results.setFill(labelColor);
        results.setLayoutX(50);
        results.setLayoutY(590);

        Line titleLine = new Line();
        titleLine.setStartX(170);
        titleLine.setEndX(170);
        titleLine.setStartY(50);
        titleLine.setEndY(110);
        titleLine.setStrokeWidth(4);
        titleLine.setStroke(Color.WHITE);

        Font titleFont = new Font("Verdana", 50);
        Text title = new Text("AI Diabetes Detector");
        title.setLayoutX(190);
        title.setLayoutY(100);
        title.setFont(titleFont);
        title.setFill(Color.WHITE);

        Font subTitleFont = new Font("Verdana", 30);
        Text subTitle = new Text("Engineering Design: Advance Health Informatics");
        subTitle.setLayoutX(50);
        subTitle.setLayoutY(150);
        subTitle.setFont(subTitleFont);
        subTitle.setFill(Color.WHITE);

        Font madeByFont = new Font("Verdana", 15);
        Text madeBy = new Text("Josh Roe, Connor Lee, Chase Tanimura, Inu Cho");
        madeBy.setLayoutX(50);
        madeBy.setLayoutY(180);
        madeBy.setFont(madeByFont);
        madeBy.setFill(Color.WHITE);

        enter.setOnAction(e -> {
            if (validateInputs(ageField, weightField, feetField, inchField, sysBloodPressureField,
                    diasBloodPressureField,
                    genderBox, hypertensionBox, smokingBox, heartDiseaseBox)) {
                loading.setVisible(true); // Show loading image
                enter.setDisable(true); // Disable button during processing
                results.setText(""); // Clear previous result

                // Run AI process in a background thread
                Task<String> task = new Task<>() {
                    @Override
                    protected String call() throws Exception {
                        return RunAI(new String[] {
                                genderBox.getValue().equals("Male") ? "0" : "1",
                                ageField.getText(),
                                hypertensionBox.getValue().equals("Yes") ? "1" : "0",
                                heartDiseaseBox.getValue().equals("Yes") ? "1" : "0",
                                smokingBox.getValue().equals("Yes") ? "1" : "0",
                                df2.format(Integer.parseInt(weightField.getText()) * 703 /
                                        Math.pow((Integer.parseInt(feetField.getText()) * 12
                                                + Integer.parseInt(inchField.getText())), 2)),
                                sysBloodPressureField.getText(),
                                diasBloodPressureField.getText(),
                                Integer.toString(Integer.parseInt(sysBloodPressureField.getText())
                                        - Integer.parseInt(diasBloodPressureField.getText()))
                        });
                    }
                };

                task.setOnSucceeded(event -> {
                    try {
                        String hasDiabetes = task.getValue();
                        double riskPercentage = Double.parseDouble(hasDiabetes) * 100;
                        results.setFont(labelFont);
                        results.setFill(labelColor);
                        results.setLayoutX(50);
                        results.setLayoutY(590);
                        results.setText("You have a " + df.format(riskPercentage) + "% risk of diabetes");
                    } catch (Exception ex) {
                        results.setText("Error occurred while processing.");
                        ex.printStackTrace();
                    } finally {
                        loading.setVisible(false); // Hide loading image
                        enter.setDisable(false); // Enable button after processing
                    }
                });

                task.setOnFailed(event -> {
                    results.setFont(new Font("Verdana", 15));
                    results.setFill(Color.RED);
                    results.setLayoutX(50);
                    results.setLayoutY(585);
                    results.setText("Error occurred while processing.");
                    loading.setVisible(false); // Hide loading image
                    enter.setDisable(false); // Enable button after processing
                });

                new Thread(task).start(); // Start the background task
            } else {
                results.setFont(new Font("Verdana", 15));
                results.setFill(Color.RED);
                results.setLayoutX(50);
                results.setLayoutY(585);
                results.setText("* Please Input Correct Values");
            }
        });

        getData.setOnAction(e -> {
            String output = ArduinoSerialReader.Reader();

            if(output == null){
                System.out.println("Error reading data from Arduino");
            } else {
                
                String[] data = output.split("/");
                sysBloodPressureField.setText(data[0]);
                diasBloodPressureField.setText(data[1]);
                
            }
        });

        ImageView imageView = new ImageView(icon);
        imageView.setFitWidth(100);
        imageView.setPreserveRatio(true);
        imageView.setLayoutX(50);
        imageView.setLayoutY(50);

        root.getChildren().addAll(imageView, loading, vbox, enter, results, titleLine, title, subTitle, madeBy, getData);
        stage.show();
    }

    public static String RunAI(String[] args) throws Exception {

        String arg = "";
        for (String s : args) {
            arg += " " + s;
        }

        System.out.println("Arguments: " + arg);

        Process process = Runtime.getRuntime()
                .exec("C:\\Users\\roejo\\OneDrive\\Desktop\\aifx\\myenv_new\\Scripts\\python.exe C:\\Users\\roejo\\OneDrive\\Desktop\\aifx\\src\\main\\java\\org\\openjfx\\test.py" + arg);

        BufferedReader stdInput = new BufferedReader(new InputStreamReader(process.getInputStream()));
        BufferedReader stdError = new BufferedReader(new InputStreamReader(process.getErrorStream()));

        String str = "";
        String s;
        while ((s = stdInput.readLine()) != null) {
            str += s;
        }

        // Read error stream
        String errorStr = "";
        while ((s = stdError.readLine()) != null) {
            errorStr += s + "\n";
        }

        // Filter out TensorFlow informational messages (they're not actual errors)
        if (!errorStr.isEmpty()) {
            // Check if it's just TensorFlow info messages
            boolean isTensorFlowInfo = errorStr.contains("oneDNN custom operations") || 
                                     errorStr.contains("TensorFlow binary is optimized") ||
                                     errorStr.contains("cpu_feature_guard") ||
                                     errorStr.contains("To enable the following instructions");
            
            if (!isTensorFlowInfo) {
                System.err.println("Python error: " + errorStr);
                throw new Exception("Python execution failed: " + errorStr);
            } else {
                // Just log TensorFlow info messages, don't treat as errors
                System.out.println("TensorFlow info: " + errorStr);
            }
        }

        System.out.println("Prediction: " + str);

        return str;
    }

    private boolean isNumeric(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean notEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }

    private boolean isSelectionValid(ComboBox<String> comboBox) {
        return comboBox.getValue() != null;
    }

    private boolean validateInputs(TextField ageField, TextField weightField, TextField feetField, TextField inchField,
            TextField sysBloodPressureField, TextField diasBloodPressureField, ComboBox<String> genderBox,
            ComboBox<String> hypertensionBox, ComboBox<String> smokingBox, ComboBox<String> heartDiseaseBox) {
        if (!isSelectionValid(genderBox) || !notEmpty(ageField.getText()) || !isNumeric(ageField.getText())
                || !isSelectionValid(hypertensionBox) || !isSelectionValid(smokingBox)
                || !isSelectionValid(heartDiseaseBox) || !notEmpty(weightField.getText())
                || !isNumeric(weightField.getText()) || !notEmpty(feetField.getText())
                || !isNumeric(feetField.getText())
                || !notEmpty(inchField.getText()) || !isNumeric(inchField.getText())
                || !notEmpty(sysBloodPressureField.getText()) || !isNumeric(sysBloodPressureField.getText())
                || !notEmpty(diasBloodPressureField.getText()) || !isNumeric(diasBloodPressureField.getText())) {
            return false;
        }
        return true;
    }
}
