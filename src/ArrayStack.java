class ArrayStack {
    private double[] arr;
    private int top;
    public ArrayStack(int cell) {
        arr = new double[cell];
        top = -1;
    }
    public void push(double value) {
        if (isFull()) {
            throw new IllegalStateException("Стек переполнен");
        }
        top = top + 1;
        arr[top] = value;
    }
    public double pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Невозможно выполнить pop для пустого стека");
        }
        double value = arr[top];
        top = top - 1;
        return value;
    }
    public boolean isEmpty() {
        return top == -1;
    }
    public boolean isFull() {
        return top == arr.length - 1;
    }
    public int size() {
        return top + 1;
    }
}