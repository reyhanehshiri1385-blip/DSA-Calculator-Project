package org.shiri;
// ریحانه شیری/ پروژه ماشین حساب در ساختمان داده و الگوریتم ها
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Infix Calculator Mini Project ===");
        System.out.print("Enter an Infix expression (e.g. (4 + 6) * 2 - 12 / 4): ");
        String infix = scanner.nextLine();

        try {
            // Convert to Postfix
            // تبدیل به پسوندی
            String postfix = Calculator.infixToPostfix(infix);

            // Convert to Prefix
            // تبدیل به پیشوندی
            String prefix = Calculator.infixToPrefix(infix);

            // Calculate final result
            // محاسبه حاصل
            double result = Calculator.evaluatePostfix(postfix);

            // Print outputs
            // چاپ خروجی‌ها
            System.out.println("\n---------------- Results ----------------");
            System.out.println("Infix Expression   : " + infix);
            System.out.println("Postfix Expression : " + postfix);
            System.out.println("Prefix Expression  : " + prefix);
            System.out.println("Calculated Result  : " + result);
            System.out.println("-----------------------------------------");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}