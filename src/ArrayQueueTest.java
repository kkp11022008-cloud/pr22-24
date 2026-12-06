public class ArrayQueueTest {
    private static int passed = 0;
    private static int failed = 0;
    public static void main(String[] args) {
        testModule();
        testADT();
        testArrayQueue();
        System.out.println();
        System.out.println("Успешно: " + passed);
        System.out.println("Ошибок: " + failed);
    }
    public static void testModule() {
        ArrayQueueModule.clear();
        check(ArrayQueueModule.isEmpty(), "Module: пустая очередь");
        for (int i = 1; i <= 5; i++) {
            ArrayQueueModule.enqueue(i * 10);
        }
        check(ArrayQueueModule.size() == 5, "Module: размер");
        check(ArrayQueueModule.element() == 10, "Module: первый элемент");
        boolean error = false;
        try {
            ArrayQueueModule.enqueue(60);
        } catch (IllegalStateException e) {
            error = true;
        }
        check(error, "Module: переполнение");
        ArrayQueueModule.dequeue();
        ArrayQueueModule.dequeue();
        ArrayQueueModule.enqueue(60);
        ArrayQueueModule.enqueue(70);
        check(ArrayQueueModule.element() == 30, "Module: циклическая работа");
        boolean correct = true;
        if (ArrayQueueModule.dequeue() != 30) correct = false;
        if (ArrayQueueModule.dequeue() != 40) correct = false;
        if (ArrayQueueModule.dequeue() != 50) correct = false;
        if (ArrayQueueModule.dequeue() != 60) correct = false;
        if (ArrayQueueModule.dequeue() != 70) correct = false;
        check(correct, "Module: порядок FIFO");
        ArrayQueueModule.clear();
        check(ArrayQueueModule.isEmpty(), "Module: очистка");
        error = false;
        try {
            ArrayQueueModule.dequeue();
        } catch (IllegalStateException e) {
            error = true;
        }
        check(error, "Module: удаление из пустой очереди");
        error = false;
        try {
            ArrayQueueModule.element();
        } catch (IllegalStateException e) {
            error = true;
        }
        check(error, "Module: получение из пустой очереди");
    }
    public static void testADT() {
        ArrayQueueADT queue = new ArrayQueueADT();
        check(ArrayQueueADT.isEmpty(queue), "ADT: пустая очередь");
        for (int i = 1; i <= 5; i++) {
            ArrayQueueADT.enqueue(queue, i * 10);
        }
        check(ArrayQueueADT.size(queue) == 5, "ADT: размер");
        check(ArrayQueueADT.element(queue) == 10, "ADT: первый элемент");
        boolean error = false;
        try {
            ArrayQueueADT.enqueue(queue, 60);
        } catch (IllegalStateException e) {
            error = true;
        }
        check(error, "ADT: переполнение");
        ArrayQueueADT.dequeue(queue);
        ArrayQueueADT.dequeue(queue);
        ArrayQueueADT.enqueue(queue, 60);
        ArrayQueueADT.enqueue(queue, 70);
        check(ArrayQueueADT.element(queue) == 30, "ADT: циклическая работа");
        boolean correct = true;
        if (ArrayQueueADT.dequeue(queue) != 30) correct = false;
        if (ArrayQueueADT.dequeue(queue) != 40) correct = false;
        if (ArrayQueueADT.dequeue(queue) != 50) correct = false;
        if (ArrayQueueADT.dequeue(queue) != 60) correct = false;
        if (ArrayQueueADT.dequeue(queue) != 70) correct = false;
        check(correct, "ADT: порядок FIFO");
        ArrayQueueADT.clear(queue);
        check(ArrayQueueADT.isEmpty(queue), "ADT: очистка");
        error = false;
        try {
            ArrayQueueADT.dequeue(queue);
        } catch (IllegalStateException e) {
            error = true;
        }
        check(error, "ADT: удаление из пустой очереди");
        error = false;
        try {
            ArrayQueueADT.element(queue);
        } catch (IllegalStateException e) {
            error = true;
        }
        check(error, "ADT: получение из пустой очереди");
    }
    public static void testArrayQueue() {
        ArrayQueue queue = new ArrayQueue();
        check(queue.isEmpty(), "Queue: пустая очередь");
        for (int i = 1; i <= 5; i++) {
            queue.enqueue(i * 10);
        }
        check(queue.size() == 5, "Queue: размер");
        check(queue.element() == 10, "Queue: первый элемент");
        boolean error = false;
        try {
            queue.enqueue(60);
        } catch (IllegalStateException e) {
            error = true;
        }
        check(error, "Queue: переполнение");
        queue.dequeue();
        queue.dequeue();
        queue.enqueue(60);
        queue.enqueue(70);
        check(queue.element() == 30, "Queue: циклическая работа");
        boolean correct = true;
        if (queue.dequeue() != 30) correct = false;
        if (queue.dequeue() != 40) correct = false;
        if (queue.dequeue() != 50) correct = false;
        if (queue.dequeue() != 60) correct = false;
        if (queue.dequeue() != 70) correct = false;
        check(correct, "Queue: порядок FIFO");
        queue.clear();
        check(queue.isEmpty(), "Queue: очистка");
        error = false;
        try {
            queue.dequeue();
        } catch (IllegalStateException e) {
            error = true;
        }
        check(error, "Queue: удаление из пустой очереди");
        error = false;
        try {
            queue.element();
        } catch (IllegalStateException e) {
            error = true;
        }
        check(error, "Queue: получение из пустой очереди");
    }
    public static void check(boolean result, String name) {
        if (result) {
            passed++;
            System.out.println("[OK] " + name);
        } else {
            failed++;
            System.out.println("[ОШИБКА] " + name);
        }
    }
}
