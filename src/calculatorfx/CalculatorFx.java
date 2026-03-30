package calculatorfx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CalculatorFx extends Application {

    // --- المتغيرات الخاصة بالمنطق (يجب أن تكون هنا لكي تراه دالة start) ---
    private CalculatorModel model = new CalculatorModel();
    private double num1 = 0;
    private String operator = "";
    private boolean start = true;

    @Override
    public void start(Stage stage) throws Exception {

        // 1. الشاشة
        TextField display = new TextField();
        display.setEditable(false);
        display.setPrefHeight(60);
        display.setAlignment(Pos.CENTER_RIGHT); // لجعل الأرقام تبدأ من اليمين كالحاسبة الحقيقية

        // 2. شبكة الأزرار
        GridPane buttonsGrid = new GridPane();
        buttonsGrid.setHgap(10);
        buttonsGrid.setVgap(10);
        buttonsGrid.setAlignment(Pos.CENTER);

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "C", "=", "+"
        };

        int row = 0;
        int col = 0;

        for (String text : buttons) {
            Button btn = new Button(text);
            btn.setPrefSize(60, 60);

            // --- برمجة الأكشن لكل زر ---
            btn.setOnAction(e -> {
                String value = btn.getText();

                if (value.matches("[0-9]")) { // إذا ضغطتِ على رقم
                    if (start) {
                        display.setText("");
                        start = false;
                    }
                    display.appendText(value);
                } 
                else if (value.equals("C")) { // زر المسح
                    display.clear();
                    num1 = 0;
                    operator = "";
                    start = true;
                } 
                else if (value.equals("=")) { // زر اليساوي
                    if (!operator.isEmpty() && !display.getText().isEmpty()) {
                        double num2 = Double.parseDouble(display.getText());
                        double result = model.calculate(num1, num2, operator);
                        display.setText(String.valueOf(result));
                        operator = "";
                        start = true;
                    }
                } 
                else { // أزرار العمليات (+, -, *, /)
                    if (!display.getText().isEmpty()) {
                        num1 = Double.parseDouble(display.getText());
                        operator = value;
                        start = true;
                    }
                }
            });

            // ربط الـ ID لزر اليساوي من أجل CSS
            if (text.equals("=")) {
                btn.setId("equals-button");
            } else if (text.matches("[/*\\-+]") || text.equals("C")) {
                btn.getStyleClass().add("operator-button");
            }

            buttonsGrid.add(btn, col, row);

            col++;
            if (col > 3) {
                col = 0;
                row++;
            }
        }

        // 3. التجميع في الحاوية
        VBox root = new VBox(15, display, buttonsGrid);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root);
        
        // ربط ملف الـ CSS (تأكدي أن اسم الملف style.css وبجانب هذا الملف)
        try {
            scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        } catch (Exception e) {
            System.out.println("ملف CSS غير موجود، سيتم تشغيل الواجهة بدونه.");
        }

        stage.setScene(scene);
        stage.setTitle("My  Calculator");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}