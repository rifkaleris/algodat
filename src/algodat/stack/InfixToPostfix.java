package algodat.stack;

/**
 * Infix to postfix conversion (shunting-yard) and postfix evaluation, using {@link LinkedStack}.
 * Operands are single letters or digits; operators are {@code + - * / % ^} and parentheses.
 * {@code ^} is right-associative, all others left-associative.
 */
public final class InfixToPostfix {
    private InfixToPostfix() {
    }

    public static String convert(String infix) {
        LinkedStack<Character> operators = new LinkedStack<>();
        StringBuilder output = new StringBuilder();
        for (char c : infix.toCharArray()) {
            if (Character.isWhitespace(c)) {
                continue;
            }
            if (Character.isLetterOrDigit(c)) {
                output.append(c);
            } else if (c == '(') {
                operators.push(c);
            } else if (c == ')') {
                while (!operators.isEmpty() && operators.peek() != '(') {
                    output.append(operators.pop());
                }
                if (operators.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched parentheses: " + infix);
                }
                operators.pop();
            } else if (isOperator(c)) {
                while (!operators.isEmpty() && operators.peek() != '('
                        && (precedence(operators.peek()) > precedence(c)
                        || (precedence(operators.peek()) == precedence(c) && c != '^'))) {
                    output.append(operators.pop());
                }
                operators.push(c);
            } else {
                throw new IllegalArgumentException("Unsupported character '" + c + "' in: " + infix);
            }
        }
        while (!operators.isEmpty()) {
            char top = operators.pop();
            if (top == '(') {
                throw new IllegalArgumentException("Mismatched parentheses: " + infix);
            }
            output.append(top);
        }
        return output.toString();
    }

    /** Evaluates a postfix expression made of single-digit operands. */
    public static int evaluate(String postfix) {
        LinkedStack<Integer> values = new LinkedStack<>();
        for (char c : postfix.toCharArray()) {
            if (Character.isDigit(c)) {
                values.push(c - '0');
            } else if (isOperator(c)) {
                if (values.size() < 2) {
                    throw new IllegalArgumentException("Malformed postfix expression: " + postfix);
                }
                int b = values.pop();
                int a = values.pop();
                values.push(apply(c, a, b));
            } else {
                throw new IllegalArgumentException("Unsupported character '" + c + "' in: " + postfix);
            }
        }
        if (values.size() != 1) {
            throw new IllegalArgumentException("Malformed postfix expression: " + postfix);
        }
        return values.pop();
    }

    private static int apply(char op, int a, int b) {
        switch (op) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                return a / b;
            case '%':
                return a % b;
            case '^':
                return (int) Math.pow(a, b);
            default:
                throw new IllegalArgumentException("Unknown operator " + op);
        }
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '%' || c == '^';
    }

    private static int precedence(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
            case '%':
                return 2;
            case '^':
                return 3;
            default:
                return 0;
        }
    }
}
