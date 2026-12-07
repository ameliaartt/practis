package practice23.z2;

public class LinkedQueue extends AbstractQueue {
    private static class Node {
        int value;
        Node next;
        Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    @Override
    public void enqueue(int element) {
        Node newNode = new Node(element, null);
        if (isEmpty()) {
            head = newNode;
        } else {
            tail.next = newNode;
        }
        tail = newNode;
        size++;
    }

    @Override
    public int element() {
        assert !isEmpty();
        return head.value;
    }

    @Override
    public int dequeue() {
        assert !isEmpty();
        int result = head.value;
        head = head.next;
        if (isEmpty()) {
            tail = null;
        }
        size--;
        return result;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }
}