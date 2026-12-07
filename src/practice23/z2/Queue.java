package practice23.z2;

public interface Queue {
    void enqueue(int element);
    int element();
    int dequeue();
    int size();
    boolean isEmpty();
    void clear();
}

