package practice27;

import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

public class hashtab {

    static class Node {
        String key;
        Object value;
        Node next;

        Node(String key, Object value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private Node[] table;
    private int capacity;

    //Реализация функций хеш-таблицы
    public void hashtabInit(int capacity) {
        this.capacity = capacity;
        this.table = new Node[capacity];
    }

    public int hashtabHash(String key) {
        return Math.abs(key.hashCode() % capacity);
    }

    public void hashtabAdd(String key, Object value) {
        int index = hashtabHash(key);
        Node newNode = new Node(key, value);

        if (table[index] == null) {
            table[index] = newNode;
        } else {
            Node current = table[index];
            Node prev = null;
            while (current != null) {
                if (current.key.equals(key)) {
                    current.value = value;
                    return;
                }
                prev = current;
                current = current.next;
            }
            prev.next = newNode;
        }
    }

    public Object hashtabLookup(String key) {
        int index = hashtabHash(key);
        Node current = table[index];

        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public boolean hashtabDelete(String key) {
        int index = hashtabHash(key);
        Node current = table[index];
        Node prev = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    table[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    public static void main(String[] args) {
        hashtab dict = new hashtab();

        dict.hashtabInit(16);

        for (int i = 1; i <= 10; i++) {
            dict.hashtabAdd("key" + i, "Value_" + i);
        }
        System.out.println("Словарь успешно создан.\n");

        String searchKey = "key5";
        Object foundValue = dict.hashtabLookup(searchKey);
        System.out.println("1. Поиск по ключу '" + searchKey + "': " + foundValue);

        String deleteKey = "key3";
        boolean isDeleted = dict.hashtabDelete(deleteKey);
        System.out.println("2. Удаление ключа '" + deleteKey + "': " + (isDeleted ? "Успешно" : "Не найдено"));

        Object deletedValue = dict.hashtabLookup(deleteKey);
        System.out.println("3. Поиск по ключу '" + deleteKey + "' после удаления: " + (deletedValue == null ? "null (не найден)" : deletedValue) + "\n");



        Set<String> hashSet = new HashSet<>();
        for (int i = 1; i <= 10; i++) {
            hashSet.add("SetElement_" + i);
        }
        System.out.println("1. HashSet создан (10 элементов). Пример извлечения (первый попавшийся): "
                + hashSet.iterator().next());

        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        int[] elements = {42, 15, 8, 99, 23, 4, 76, 31, 50, 11};
        for (int num : elements) {
            priorityQueue.add(num);
        }

        System.out.println("2. Извлечение 3-х элементов из PriorityQueue (всегда извлекается минимальный элемент):");
        for (int i = 0; i < 3; i++) {
            System.out.println("   -> Извлечено: " + priorityQueue.poll());
        }
    }
}
