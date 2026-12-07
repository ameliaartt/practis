package practice23.z1;

public class ArrayQueue {
    private int[] elements;
    private int head;
    private int size;

    public ArrayQueue() {
        elements = new int[2];
        head = 0;
        size = 0;
    }

    public void enqueue(int element) {
        if (size == elements.length) resize(elements.length * 2);
        elements[(head + size) % elements.length] = element;
        size++;
    }

    public int element() {
        assert size > 0;
        return elements[head];
    }

    public int dequeue() {
        assert size > 0;
        int result = elements[head];
        head = (head + 1) % elements.length;
        size--;
        return result;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void clear() {
        elements = new int[2];
        head = 0;
        size = 0;
    }

    private void resize(int newCapacity) {
        int[] newElements = new int[newCapacity];
        for (int i = 0; i < size; i++) {
            newElements[i] = elements[(head + i) % elements.length];
        }
        elements = newElements;
        head = 0;
    }
}
