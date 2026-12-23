package javafxtictactoegame;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class javafxtictactoegame extends Application {

    // متغيرات حالة اللعبة (مشابهة لفكرة firstNum و operator في كودك)
    private char whoseTurn = 'X';
    private boolean gameOver = false;
    private Button[][] cells = new Button[3][3];
    private Label lblStatus;
    private RadioButton rbX;
    private RadioButton rbO;

    @Override
    public void start(Stage primaryStage) {
        // 1. Label لعرض حالة اللعبة والدور الحالي (مفهوم من شابتر 16)
        lblStatus = new Label("X's turn to play");
        lblStatus.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        // 2. RadioButtons + ToggleGroup لاختيار اللاعب الذي يبدأ (مفهوم من شابتر 16)
        Label lblStart = new Label("Start with:");
        rbX = new RadioButton("X");
        rbO = new RadioButton("O");
        ToggleGroup group = new ToggleGroup();
        rbX.setToggleGroup(group);
        rbO.setToggleGroup(group);
        rbX.setSelected(true); // X هو الافتراضي

        // التعامل مع حدث تغيير الاختيار باستخدام Lambda Expression (شابتر 15 و 16)
        rbX.setOnAction(e -> resetGame());
        rbO.setOnAction(e -> resetGame());

        HBox topOptions = new HBox(10, lblStart, rbX, rbO);
        topOptions.setAlignment(Pos.CENTER);

        // 3. GridPane لعمل شبكة 3x3 للخلايا (Case Study: Tic-Tac-Toe في شابتر 16)
        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setHgap(8);
        gridPane.setVgap(8);

        String cellStyle = "-fx-font-size: 28px; -fx-font-weight: bold; -fx-pref-width: 80px; -fx-pref-height: 80px;";

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                cells[row][col] = createCell(row, col, cellStyle);
                gridPane.add(cells[row][col], col, row);
            }
        }

        // 4. Button لإعادة تشغيل اللعبة (Reset)
        Button btnReset = new Button("New Game");
        btnReset.setStyle("-fx-font-size: 16px; -fx-pref-width: 120px;");
        btnReset.setOnAction(e -> resetGame());

        // تجميع العناصر السفلية في VBox
        VBox bottomBox = new VBox(10, lblStatus, btnReset);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setPadding(new Insets(10, 0, 0, 0));

        // 5. BorderPane كحاوية رئيسية (مفهوم تخطيط من شابتر 16)
        BorderPane mainLayout = new BorderPane();
        mainLayout.setPadding(new Insets(15));
        mainLayout.setTop(topOptions);
        mainLayout.setCenter(gridPane);
        mainLayout.setBottom(bottomBox);

        Scene scene = new Scene(mainLayout, 320, 400);
        primaryStage.setTitle("Tic-Tac-Toe (X - O)");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // دالة مساعدة لإنشاء كل خلية وربطها بالحدث (بنفس أسلوب createButton في كودك)
    private Button createCell(int row, int col, String style) {
        Button btn = new Button("");
        btn.setStyle(style);

        // استخدام Lambda Expression للتعامل مع النقرة (ActionEvent)
        btn.setOnAction(e -> handleCellClick(row, col));

        return btn;
    }

    // دالة معالجة المنطق عند الضغط على أي خلية (بنفس أسلوب handleButtonClick في كودك)
    private void handleCellClick(int row, int col) {
        // إذا انتهت اللعبة أو الخلية ممتلئة بالفعل، لا تفعل شيئاً
        if (gameOver || !cells[row][col].getText().isEmpty()) {
            return;
        }

        // وضع رمز اللاعب الحالي (X أو O) وتلوينه
        cells[row][col].setText(String.valueOf(whoseTurn));
        if (whoseTurn == 'X') {
            cells[row][col].setStyle(cells[row][col].getStyle() + "-fx-text-fill: blue;");
        } else {
            cells[row][col].setStyle(cells[row][col].getStyle() + "-fx-text-fill: red;");
        }

        // فحص الفوز أو التعادل أو تبديل الدور (منطق Case Study شابتر 16)
        if (isWon(whoseTurn)) {
            lblStatus.setText(whoseTurn + " won! The game is over");
            gameOver = true;
        } else if (isFull()) {
            lblStatus.setText("Draw! The game is over");
            gameOver = true;
        } else {
            // تبديل الدور
            whoseTurn = (whoseTurn == 'X') ? 'O' : 'X';
            lblStatus.setText(whoseTurn + "'s turn to play");
        }
    }

    // دالة فحص الفوز (الصفوف، الأعمدة، والأقطار) كما وردت في شابتر 16
    private boolean isWon(char token) {
        String t = String.valueOf(token);

        // فحص الصفوف
        for (int i = 0; i < 3; i++) {
            if (cells[i][0].getText().equals(t) &&
                cells[i][1].getText().equals(t) &&
                cells[i][2].getText().equals(t)) {
                return true;
            }
        }

        // فحص الأعمدة
        for (int j = 0; j < 3; j++) {
            if (cells[0][j].getText().equals(t) &&
                cells[1][j].getText().equals(t) &&
                cells[2][j].getText().equals(t)) {
                return true;
            }
        }

        // فحص القطر الرئيسي
        if (cells[0][0].getText().equals(t) &&
            cells[1][1].getText().equals(t) &&
            cells[2][2].getText().equals(t)) {
            return true;
        }

        // فحص القطر الفرعي
        if (cells[0][2].getText().equals(t) &&
            cells[1][1].getText().equals(t) &&
            cells[2][0].getText().equals(t)) {
            return true;
        }

        return false;
    }

    // دالة فحص امتلاء اللوحة (التعادل) كما وردت في شابتر 16
    private boolean isFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (cells[i][j].getText().isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    // دالة إعادة ضبط اللعبة
    private void resetGame() {
        whoseTurn = rbX.isSelected() ? 'X' : 'O';
        gameOver = false;
        lblStatus.setText(whoseTurn + "'s turn to play");

        String baseStyle = "-fx-font-size: 28px; -fx-font-weight: bold; -fx-pref-width: 80px; -fx-pref-height: 80px;";
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                cells[i][j].setText("");
                cells[i][j].setStyle(baseStyle);
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}