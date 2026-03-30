/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculatorfx;

/**
 *
 * @author hp
 */
class CalculatorModel {
    
    // دالة الحساب - لا علاقة لها بالواجهة
    public double calculate(double n1, double n2, String op) {
        switch (op) {
            case "+": return n1 + n2;
            case "-": return n1 - n2;
            case "*": return n1 * n2;
            case "/": 
                if (n2 == 0) return 0; // حماية من القسمة على صفر
                return n1 / n2;
            default: return 0;
        }
    }
    
}
