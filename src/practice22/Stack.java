package practice22;


public class Stack<T> {
    private Object[] arr;
    private int top;
    private final int capacity;

    public Stack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Ёмкость стека должна быть > 0");
        }
        this.capacity = capacity;
        this.arr = new Object[capacity];
        this.top = -1;
    }

    public void push(T value) {
        if (isFull()) {
            throw new StackOverflowException(
                    "Невозможно выполнить PUSH: стек переполнен (ёмкость = " + capacity + ")");
        }
        arr[++top] = value;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException("Невозможно выполнить POP для пустого стека");
        }
        T value = (T) arr[top];
        arr[top] = null;
        top--;
        return value;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException("Стек пуст, peek() невозможен");
        }
        return (T) arr[top];
    }

    public boolean isEmpty() { return top == -1; }
    public boolean isFull()  { return top == capacity - 1; }
    public int size()        { return top + 1; }
    public int getCapacity() { return capacity; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Stack[");
        for (int i = 0; i <= top; i++) {
            sb.append(arr[i]);
            if (i < top) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}

//Исключения для защиты от дурака
class EmptyStackException extends RuntimeException {
    public EmptyStackException(String msg) { super(msg); }
}
class StackOverflowException extends RuntimeException {
    public StackOverflowException(String msg) { super(msg); }
}
class InvalidExpressionException extends RuntimeException {
    public InvalidExpressionException(String msg) { super(msg); }
}
class DivisionByZeroException extends RuntimeException {
    public DivisionByZeroException(String msg) { super(msg); }
}
