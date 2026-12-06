public class ArrayQueueADT {
    private int[] elements;
    private int head;
    private int size;
    public ArrayQueueADT() {
        elements = new int[5];
        head = 0;
        size = 0;
    }
    public static void enqueue(ArrayQueueADT queue, int element) {
        if (queue.size == queue.elements.length) {
            throw new IllegalStateException("Очередь заполнена");
        }
        int tail = (queue.head + queue.size) % queue.elements.length;
        queue.elements[tail] = element;
        queue.size++;
    }
    public static int element(ArrayQueueADT queue) {
        if (queue.size == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
        return queue.elements[queue.head];
    }
    public static int dequeue(ArrayQueueADT queue) {
        if (queue.size == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
        int result = queue.elements[queue.head];
        queue.head = (queue.head + 1) % queue.elements.length;
        queue.size--;
        if (queue.size == 0) {
            queue.head = 0;
        }
        return result;
    }
    public static int size(ArrayQueueADT queue) {
        return queue.size;
    }
    public static boolean isEmpty(ArrayQueueADT queue) {
        return queue.size == 0;
    }
    public static void clear(ArrayQueueADT queue) {
        for (int i = 0; i < queue.elements.length; i++) {
            queue.elements[i] = 0;
        }
        queue.head = 0;
        queue.size = 0;
    }
}
