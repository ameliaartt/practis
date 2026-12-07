package practice23.z1;

public class ArrayQueueModule {
    private static int[] elements = new int[2];
    private static int head = 0;
    private static int size = 0;

    public static void enqueue(int element) {
        if (size == elements.length) {
            resize(elements.length * 2);
        }
        elements[(head + size) % elements.length] = element;
        size++;
    }

    public static int element() {
        assert size > 0 : "Queue is empty";
        return elements[head];
    }

    public static int dequeue() {
        assert size > 0 : "Queue is empty";
        int result = elements[head];
        elements[head] = 0;
        head = (head + 1) % elements.length;
        size--;
        return result;
    }

    public static int size() {
        return size;
    }

    public static boolean isEmpty() {
        return size == 0;
    }

    public static void clear() {
        head = 0;
        size = 0;
        elements = new int[2];
    }

    private static void resize(int newCapacity) {
        int[] newElements = new int[newCapacity];
        for (int i = 0; i < size; i++) {
            newElements[i] = elements[(head + i) % elements.length];
        }
        elements = newElements;
        head = 0;
    }
}