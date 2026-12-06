public class ArrayQueue {
    private int[] elements;
    private int head;
    private int size;
    public ArrayQueue() {
        elements = new int[5];
        head = 0;
        size = 0;
    }
    public void enqueue(int element) {
        if (size == elements.length) {
            throw new IllegalStateException("Очередь заполнена");
        }
        int tail = (head + size) % elements.length;
        elements[tail] = element;
        size++;
    }
    public int element() {
        if (size == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
        return elements[head];
    }
    public int dequeue() {
        if (size == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
        int result = elements[head];
        head = (head + 1) % elements.length;
        size--;
        if (size == 0) {
            head = 0;
        }
        return result;
    }
    public int size() {
        return size;
    }
    public boolean isEmpty() {
        return size == 0;
    }
    public void clear() {
        for (int i = 0; i < elements.length; i++) {
            elements[i] = 0;
        }
        head = 0;
        size = 0;
    }
}
