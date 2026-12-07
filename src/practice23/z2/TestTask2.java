package practice23.z2;

public class TestTask2 {
    public static void main(String[] args) {
        System.out.println("Тест LinkedQueue");
        Queue linkedQueue = new LinkedQueue();

        System.out.println("isEmpty: " + linkedQueue.isEmpty());
        linkedQueue.enqueue(1);
        linkedQueue.enqueue(2);
        linkedQueue.enqueue(3);
        System.out.println("size: " + linkedQueue.size());
        System.out.println("element: " + linkedQueue.element());
        System.out.println("dequeue: " + linkedQueue.dequeue());
        System.out.println("dequeue: " + linkedQueue.dequeue());
        System.out.println("size: " + linkedQueue.size());
        System.out.println("isEmpty: " + linkedQueue.isEmpty());
        System.out.println("dequeue: " + linkedQueue.dequeue());
        System.out.println("isEmpty: " + linkedQueue.isEmpty());
        System.out.println();

        System.out.println("Тест clear");
        linkedQueue.enqueue(10);
        linkedQueue.enqueue(20);
        linkedQueue.enqueue(30);
        System.out.println("size перед clear: " + linkedQueue.size());
        linkedQueue.clear();
        System.out.println("size после clear: " + linkedQueue.size());
        System.out.println("isEmpty: " + linkedQueue.isEmpty());
        System.out.println();

        System.out.println("Тест ArrayQueue через интерфейс Queue");
        Queue arrayQueue = new ArrayQueue();
        arrayQueue.enqueue(100);
        arrayQueue.enqueue(200);
        arrayQueue.enqueue(300);
        System.out.println("size: " + arrayQueue.size());
        System.out.println("Элементы:");
        while (!arrayQueue.isEmpty()) {
            System.out.print(arrayQueue.dequeue() + " ");
        }
        System.out.println();
        System.out.println();

        System.out.println("Тест полиморфизма");
        Queue[] queues = {new LinkedQueue(), new ArrayQueue()};
        for (int i = 0; i < queues.length; i++) {
            queues[i].enqueue(i * 10 + 1);
            queues[i].enqueue(i * 10 + 2);
            System.out.println("Queue " + i + " size: " + queues[i].size());
            System.out.println("Queue " + i + " element: " + queues[i].element());
        }
    }
}
