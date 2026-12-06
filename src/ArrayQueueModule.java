public class ArrayQueueModule {
    private static int[] elements = new int[5];
    private static int head = 0;
    private static int size = 0;
    public static void enqueue(int element) {
        if (size == elements.length) {
            throw new IllegalStateException("Очередь заполнена");
        }
        int tail = (head + size) % elements.length;
        elements[tail] = element;
        size++;
    }
    public static int element() {
        if (size == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
        return elements[head];
    }
    public static int dequeue() {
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
    public static int size() {
        return size;
    }
    public static boolean isEmpty() {
        return size == 0;
    }
    public static void clear() {
        for (int i = 0; i < elements.length; i++) {
            elements[i] = 0;
        }
        head = 0;
        size = 0;
    }
}
