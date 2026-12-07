package practice23.z2;

public class ArrayQueue extends AbstractQueue {
    private int[] elements;
    private int head;
    private int size;

    public ArrayQueue() {
        elements = new int[2];
        head = 0;
        size = 0;
    }

    @Override
    public void enqueue(int element) {
        ensureCapacity();
        elements[(head + size) % elements.length] = element;
        size++;
    }

    @Override
    public int element() {
        assert size > 0 : "Queue is empty";
        return elements[head];
    }

    @Override
    public int dequeue() {
        assert size > 0 : "Queue is empty";
        int result = elements[head];
        elements[head] = 0;
        head = (head + 1) % elements.length;
        size--;
        return result;
    }

    @Override
    public int size() {
        return size;
    }

    private void ensureCapacity() {
        if (size == elements.length) {
            resize(elements.length * 2);
        }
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
