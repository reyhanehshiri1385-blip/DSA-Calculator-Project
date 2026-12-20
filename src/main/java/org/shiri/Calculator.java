// ریحانه شیری / پروژه ماشین حساب در ساختمان داده و الگوریتم ها
package org.shiri;
public class Calculator{
    // Define precedence of operators
    // تعیین اولویت عملگرها
    public static int getPrecedence(char ch) {
        if (ch == '+' || ch == '-') {
            return 1;
        }
        if (ch == '*' || ch == '/') {
            return 2;
        }
        if (ch == '^') {
            return 3;
        }
        return -1;
    }

    // 1. Convert Infix to Postfix
    // ۱. تبدیل میانوندی به پسوندی
    public static String infixToPostfix(String expression) {
        String result = "";
        MyStack<Character> stack = new MyStack<>(100);

        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);

            // Skip spaces
            // نادیده گرفتن فاصله‌ها
            if (c == ' ') {
                continue;
            }

            // Read full number (for multi-digit numbers like 18, 110)
            // خواندن عدد کامل (برای اعداد چند رقمی)
            if (Character.isDigit(c)) {
                while (i < expression.length() && Character.isDigit(expression.charAt(i))) {
                    result = result + expression.charAt(i);
                    i++;
                }
                result = result + " ";
                // برای اینکه یک کاراکتر بعد از عدد نادیده گرفته نشود
                i--; // Step back by one / برگشت یک گام به عقب
            }
            // If opening parenthesis
            // اگر پرانتز باز بود
            else if (c == '(') {
                stack.push(c);
            }
            // If closing parenthesis
            // اگر پرانتز بسته بود
            else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    result = result + stack.pop() + " ";
                }
                if (!stack.isEmpty()) {
                    stack.pop(); // Remove '(' / پرانتز باز را دور بینداز
                }
            }
            // If operator (+, -, *, /, ^)
            // اگر عملگر بود
            else {
                while (!stack.isEmpty() && getPrecedence(c) <= getPrecedence(stack.peek())) {
                    result = result + stack.pop() + " ";
                }
                stack.push(c);
            }
        }
        // از حلقه for بیرون آمدیم
        // Pop remaining operators
        // خالی کردن عملگرهای باقی‌مانده در پشته
        while (!stack.isEmpty()) {
            result = result + stack.pop() + " ";
        }

        return result.trim();
    }

    // 2. Convert Infix to Prefix
    // ۲. تبدیل میانوندی به پیشوندی
    // 2. Convert Infix to Prefix using 2 Stacks
    // ۲. تبدیل میانوندی به پیشوندی با استفاده از دو پشته
    public static String infixToPrefix(String expression) {
        // پشته اول: برای نگهداری عملوندها و عبارات پیشوندی ساخته شده
        MyStack<String> operandStack = new MyStack<>(100);

        // پشته دوم: برای نگهداری عملگرها و پرانتزها
        MyStack<Character> operatorStack = new MyStack<>(100);

        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);

            // نادیده گرفتن فاصله‌ها
            if (c == ' ') {
                continue;
            }

            //  اگر عملوند باشد (عدد)، آن را داخل پشته عملوندی قرار می‌دهیم
            if (Character.isDigit(c)) {
                String num = "";
                while (i < expression.length() && Character.isDigit(expression.charAt(i))) {
                    num = num + expression.charAt(i);
                    i++;
                }
                operandStack.push(num);
                i--; // جبران گام اضافی حلقه while
            }
            // اگر پرانتز باز باشد، وارد پشته عملگرها می‌شود
            else if (c == '(') {
                operatorStack.push(c);
            }
            // اگر پرانتز بسته باشد، تا رسیدن به پرانتز باز عملگرها را برمی‌داریم
            else if (c == ')') {
                while (!operatorStack.isEmpty() && operatorStack.peek() != '(') {
                    char op = operatorStack.pop();
                    String op2 = operandStack.pop(); // دومین عملوند برداشته شده
                    String op1 = operandStack.pop(); // اولین عملوند برداشته شده

                    // ساخت معادل پیشوندی به صورت op || op1 || op2
                    String prefixExpr = op + " " + op1 + " " + op2;
                    operandStack.push(prefixExpr);
                }
                // پرانتز باز ')' را از پشته خارج می‌کنیم
                if (!operatorStack.isEmpty()) {
                    operatorStack.pop();
                }
            }
            // اگر کاراکتر یک عملگر باشد (+, -, *, /, ^)
            else {
                // تا زمانی که عملگر فعلی نسبت به بالای پشته تقدم نداشته باشد (اولویتش کمتر یا مساوی باشد)
                while (!operatorStack.isEmpty() &&
                        operatorStack.peek() != '(' &&
                        getPrecedence(c) <= getPrecedence(operatorStack.peek())) {

                    char op = operatorStack.pop();
                    String op2 = operandStack.pop();
                    String op1 = operandStack.pop();

                    // ساخت عبارت پیشوندی: op || op1 || op2
                    String prefixExpr = op + " " + op1 + " " + op2;
                    operandStack.push(prefixExpr);
                }
                // عملگر فعلی را داخل پشته قرار می‌دهیم (ادامه مرحله ۳)
                operatorStack.push(c);
            }
        }

        // اگر پشته عملگر خالی نباشد، باقی‌مانده‌ها را به همین شکل ترکیب می‌کنیم
        while (!operatorStack.isEmpty()) {
            char op = operatorStack.pop();
            String op2 = operandStack.pop();
            String op1 = operandStack.pop();

            String prefixExpr = op + " " + op1 + " " + op2;
            operandStack.push(prefixExpr);
        }

        // معادل پیشوندی نهایی روی پشته عملوندی قرار دارد
        return operandStack.pop();
    }
    // کامپیوتر نمی تواند عبارت میانوندی را حاصلش را حساب کند، حتما باید اول به پسوندی تبدیل شود.
    // 3. Evaluate Postfix expression
    // ۳. محاسبه مقدار عبارت پسوندی
    public static double evaluatePostfix(String postfix) {
        MyStack<Double> stack = new MyStack<>(100);
        // عبارت پسوندی را قسمت بندی می کنیم ( توکن بندی می کنیم )
        String[] tokens = postfix.split(" ");

        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i];

            if (token.isEmpty()) {
                continue;
            }

            // If token is number, push to stack
            // اگر توکن عدد بود، درون پشته بگذار
            if (Character.isDigit(token.charAt(0))) {
                stack.push(Double.parseDouble(token));
            }
            // If token is operator, pop two numbers and calculate
            // اگر توکن عملگر بود، دو عدد بردار و محاسبه کن
            else {
                double val2 = stack.pop();
                double val1 = stack.pop();

                char op = token.charAt(0);
                if (op == '+') {
                    stack.push(val1 + val2);
                } else if (op == '-') {
                    stack.push(val1 - val2);
                } else if (op == '*') {
                    stack.push(val1 * val2);
                } else if (op == '/') {
                    stack.push(val1 / val2);
                } else if (op == '^') {
                    stack.push(Math.pow(val1, val2));
                }
            }
        }

        return stack.pop();
    }}
