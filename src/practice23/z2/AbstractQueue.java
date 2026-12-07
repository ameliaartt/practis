package practice23.z2;

public abstract class AbstractQueue implements Queue {
    @Override
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override
    public void clear() {
        while (!isEmpty()) {
            dequeue();
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        int tempSize = size();
        return sb.append("]").toString();
    }
}
