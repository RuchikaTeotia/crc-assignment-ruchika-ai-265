import java.util.*;

public class ExpressionEvaluator {

    // Function to check precedence
    public static int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    }

    // Function to apply operation
    public static int applyOp(int a, int b, char op) {
        if (op == '+') return a + b;
        if (op == '-') return a - b;
        if (op == '*') return a * b;
        if (op == '/') return a / b;
        return 0;
    }

    // Function to evaluate expression
    public static int evaluate(String exp) {

        Stack<Integer> values = new Stack<>();
        Stack<Character> ops = new Stack<>();

        for (int i = 0; i < exp.length(); i++) {

            char ch = exp.charAt(i);

            // Skip spaces
            if (ch == ' ') continue;

            // If number
            if (Character.isDigit(ch)) {
                int num = 0;

                while (i < exp.length() && Character.isDigit(exp.charAt(i))) {
                    num = num * 10 + (exp.charAt(i) - '0');
                    i++;
                }
                i--;
                values.push(num);
            }

            // If '('
            else if (ch == '(') {
                ops.push(ch);
            }

            // If ')'
            else if (ch == ')') {
                while (ops.peek() != '(') {
                    int b = values.pop();
                    int a = values.pop();
                    values.push(applyOp(a, b, ops.pop()));
                }
                ops.pop(); // remove '('
            }

            // If operator
            else {
                while (!ops.isEmpty() && precedence(ops.peek()) >= precedence(ch)) {
                    int b = values.pop();
                    int a = values.pop();
                    values.push(applyOp(a, b, ops.pop()));
                }
                ops.push(ch);
            }
        }

        // Final calculation
        while (!ops.isEmpty()) {
            int b = values.pop();
            int a = values.pop();
            values.push(applyOp(a, b, ops.pop()));
        }

        return values.pop();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter expression: ");
        String exp = sc.nextLine();

        int result = evaluate(exp);

        System.out.println("Result: " + result);

        sc.close();
    }
}
