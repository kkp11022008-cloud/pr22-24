class RpnCalculator {
    public double calculate(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("Выражение не должно быть пустым");
        }
        String[] tokens = expression.trim().split("\\s+");
        ArrayStack stack = new ArrayStack(tokens.length);
        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i];
            if (isOperator(token)) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Невозможно выполнить pop для пустого стека");
                }
                double right = stack.pop();
                double left = stack.pop();
                double result;
                switch (token) {
                    case "+":
                        result = left + right;
                        break;
                    case "-":
                        result = left - right;
                        break;
                    case "*":
                        result = left * right;
                        break;
                    case "/":
                        if (right == 0) {
                            throw new ArithmeticException("Деление на ноль невозможно");
                        }
                        result = left / right;
                        break;
                    default:
                        throw new IllegalArgumentException("Неизвестная операция");
                }
                stack.push(result);
            } else {
                try {
                    double number = Double.parseDouble(token);
                    if (Double.isNaN(number) || Double.isInfinite(number)) {
                        throw new NumberFormatException();
                    }
                    stack.push(number);
                } catch (NumberFormatException exception) {
                    throw new IllegalArgumentException("Некорректный элемент выражения: " + token);
                }
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Некорректное выражение. В стеке осталось элементов: " + stack.size());
        }
        return stack.pop();
    }
    private boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }
}