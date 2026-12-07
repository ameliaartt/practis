package practice28;


public class DoubleHashTable<V> {

    private static class Entry<V> {
        Double key;
        V value;
        Entry<V> next;

        Entry(Double key, V value, Entry<V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Entry<V>[] buckets;
    private int size;
    private int capacity;

    @SuppressWarnings("unchecked")
    public DoubleHashTable(int capacity) {
        this.capacity = capacity;
        this.buckets = new Entry[capacity];
        this.size = 0;
    }

    private int hash(Double key) {
        long bits = Double.doubleToLongBits(key);
        int h = (int) (bits ^ (bits >>> 32));
        return (h & 0x7FFFFFFF) % capacity;
    }

    public void put(Double key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Ключ не может быть null");
        }
        int index = hash(key);

        for (Entry<V> e = buckets[index]; e != null; e = e.next) {
            if (e.key.equals(key)) {
                e.value = value;
                return;
            }
        }

        buckets[index] = new Entry<>(key, value, buckets[index]);
        size++;
    }

    public V get(Double key) {
        if (key == null) return null;
        int index = hash(key);

        for (Entry<V> e = buckets[index]; e != null; e = e.next) {
            if (e.key.equals(key)) {
                return e.value;
            }
        }
        return null;
    }

    public boolean remove(Double key) {
        if (key == null) return false;
        int index = hash(key);
        Entry<V> prev = null;

        for (Entry<V> e = buckets[index]; e != null; e = e.next) {
            if (e.key.equals(key)) {
                if (prev == null) {
                    buckets[index] = e.next;
                } else {
                    prev.next = e.next;
                }
                size--;
                return true;
            }
            prev = e;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public static void main(String[] args) {
        DoubleHashTable<String> table = new DoubleHashTable<>(16);

        table.put(3.14, "Pi");
        table.put(2.71, "Euler's number");
        table.put(3.140000, "Pi (duplicate key test)");

        System.out.println("Значение для 3.14: " + table.get(3.14));
        System.out.println("Значение для 2.71: " + table.get(2.71));
        System.out.println("Размер таблицы: " + table.size());
    }
}