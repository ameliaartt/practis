package practice23.z1;

public class TestTask1 {
    public static void main(String[] args) {
        System.out.println("Тест ArrayQueueModule");
        ArrayQueueModule.clear();
        System.out.println("isEmpty: " + ArrayQueueModule.isEmpty());
        ArrayQueueModule.enqueue(10);
        ArrayQueueModule.enqueue(20);
        ArrayQueueModule.enqueue(30);
        System.out.println("size: " + ArrayQueueModule.size());
        System.out.println("element: " + ArrayQueueModule.element());
        System.out.println("dequeue: " + ArrayQueueModule.dequeue());
        System.out.println("dequeue: " + ArrayQueueModule.dequeue());
        System.out.println("size: " + ArrayQueueModule.size());
        System.out.println("isEmpty: " + ArrayQueueModule.isEmpty());
        ArrayQueueModule.clear();
        System.out.println("isEmpty после clear: " + ArrayQueueModule.isEmpty());
        System.out.println();

        System.out.println("Тест ArrayQueueADT");
        ArrayQueueADT queue1 = new ArrayQueueADT();
        ArrayQueueADT queue2 = new ArrayQueueADT();

        ArrayQueueADT.enqueue(queue1, 100);
        ArrayQueueADT.enqueue(queue1, 200);
        ArrayQueueADT.enqueue(queue2, 300);

        System.out.println("queue1 size: " + ArrayQueueADT.size(queue1));
        System.out.println("queue2 size: " + ArrayQueueADT.size(queue2));
        System.out.println("queue1 element: " + ArrayQueueADT.element(queue1));
        System.out.println("queue1 dequeue: " + ArrayQueueADT.dequeue(queue1));
        System.out.println("queue2 dequeue: " + ArrayQueueADT.dequeue(queue2));
        System.out.println();

        System.out.println("Тест ArrayQueue");
        ArrayQueue queue = new ArrayQueue();
        for (int i = 1; i <= 5; i++) {
            queue.enqueue(i * 10);
        }
        System.out.println("size: " + queue.size());
        System.out.println("Элементы очереди:");
        while (!queue.isEmpty()) {
            System.out.print(queue.dequeue() + " ");
        }
        System.out.println("\nisEmpty: " + queue.isEmpty());
        System.out.println();

        System.out.println("Тест циклического буфера");
        ArrayQueue cyclicQueue = new ArrayQueue();
        for (int i = 0; i < 10; i++) {
            cyclicQueue.enqueue(i);
            if (i % 3 == 0 && i > 0) {
                cyclicQueue.dequeue();
            }
        }
        System.out.println("size после добавления 10 и удаления нескольких: " + cyclicQueue.size());
        System.out.println("Элементы:");
        while (!cyclicQueue.isEmpty()) {
            System.out.print(cyclicQueue.dequeue() + " ");
        }
        System.out.println();
    }
}