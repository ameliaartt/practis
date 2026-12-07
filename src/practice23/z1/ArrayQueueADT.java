package practice23.z1;

public class ArrayQueueADT {
    int[] elements;
    int head;
    int size;

    public ArrayQueueADT() {
        elements = new int[2];
        head = 0;
        size = 0;
    }

    public static void enqueue(ArrayQueueADT instance, int element) {
        assert instance != null;
        if (instance.size == instance.elements.length) {
            resize(instance, instance.elements.length * 2);
        }
        instance.elements[(instance.head + instance.size) % instance.elements.length] = element;
        instance.size++;
    }

    public static int element(ArrayQueueADT instance) {
        assert instance != null && instance.size > 0;
        return instance.elements[instance.head];
    }

    public static int dequeue(ArrayQueueADT instance) {
        assert instance != null && instance.size > 0;
        int result = instance.elements[instance.head];
        instance.head = (instance.head + 1) % instance.elements.length;
        instance.size--;
        return result;
    }

    public static int size(ArrayQueueADT instance) {
        assert instance != null;
        return instance.size;
    }

    public static boolean isEmpty(ArrayQueueADT instance) {
        assert instance != null;
        return instance.size == 0;
    }

    public static void clear(ArrayQueueADT instance) {
        assert instance != null;
        instance.elements = new int[2];
        instance.head = 0;
        instance.size = 0;
    }

    private static void resize(ArrayQueueADT instance, int newCapacity) {
        int[] newElements = new int[newCapacity];
        for (int i = 0; i < instance.size; i++) {
            newElements[i] = instance.elements[(instance.head + i) % instance.elements.length];
        }
        instance.elements = newElements;
        instance.head = 0;
    }
}
