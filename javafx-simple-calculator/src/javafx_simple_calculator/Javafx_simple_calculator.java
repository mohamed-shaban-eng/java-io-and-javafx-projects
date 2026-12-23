package Javafx_simple_calculator;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Javafx_simple_calculator extends Application {

    private double firstNum = 0;
    private String operator = "";
    private TextField screen;

    @Override
    public void start(Stage primaryStage) {
        
        screen = new TextField();
        screen.setEditable(false);
        screen.setStyle("-fx-font-size: 24px;");

        String btnStyle = "-fx-font-size: 18px; -fx-pref-width: 50px; -fx-pref-height: 50px;";

        HBox row1 = new HBox(10); 
        Button btn7 = createButton("7", btnStyle);
        Button btn8 = createButton("8", btnStyle);
        Button btn9 = createButton("9", btnStyle);
        Button btnDiv = createButton("/", btnStyle);
        row1.getChildren().addAll(btn7, btn8, btn9, btnDiv);

        HBox row2 = new HBox(10);
        Button btn4 = createButton("4", btnStyle);
        Button btn5 = createButton("5", btnStyle);
        Button btn6 = createButton("6", btnStyle);
        Button btnMul = createButton("*", btnStyle);
        row2.getChildren().addAll(btn4, btn5, btn6, btnMul);

        HBox row3 = new HBox(10);
        Button btn1 = createButton("1", btnStyle);
        Button btn2 = createButton("2", btnStyle);
        Button btn3 = createButton("3", btnStyle);
        Button btnSub = createButton("-", btnStyle);
        row3.getChildren().addAll(btn1, btn2, btn3, btnSub);

        HBox row4 = new HBox(10);
        Button btnC = createButton("C", btnStyle);
        Button btn0 = createButton("0", btnStyle);
        Button btnEq = createButton("=", btnStyle);
        Button btnAdd = createButton("+", btnStyle);
        row4.getChildren().addAll(btnC, btn0, btnEq, btnAdd);

        VBox mainLayout = new VBox(15); 
        mainLayout.setPadding(new Insets(20, 20, 20, 20)); 
        mainLayout.getChildren().addAll(screen, row1, row2, row3, row4);

        Scene scene = new Scene(mainLayout, 270, 360);
        primaryStage.setTitle("Simple Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private Button createButton(String text, String style) {
        Button btn = new Button(text);
        btn.setStyle(style);
        
        btn.setOnAction(e -> handleButtonClick(text));
        
        return btn;
    }

    private void handleButtonClick(String value) {
        switch (value) {
            case "C":
                screen.clear();
                firstNum = 0;
                operator = "";
                break;

            case "+": case "-": case "*": case "/":
                if (!screen.getText().isEmpty()) {
                    firstNum = Double.parseDouble(screen.getText());
                    operator = value;
                    screen.clear();
                }
                break;

            case "=":
                if (!screen.getText().isEmpty() && !operator.isEmpty()) {
                    double secondNum = Double.parseDouble(screen.getText());
                    double result = 0;

                    switch (operator) {
                        case "+": result = firstNum + secondNum; break;
                        case "-": result = firstNum - secondNum; break;
                        case "*": result = firstNum * secondNum; break;
                        case "/": 
                            if (secondNum == 0) {
                                screen.setText("Error");
                                return;
                            }
                            result = firstNum / secondNum; 
                            break;
                    }
                    screen.setText(String.valueOf(result));
                    operator = "";
                }
                break;

            default:
                if (screen.getText().equals("Error")) screen.clear();
                screen.appendText(value);
                break;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}