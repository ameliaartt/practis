package practice28;

import java.util.HashMap;
import java.util.Map;

public class Solution {

    public static Map<String, String> createMap() {
        Map<String, String> map = new HashMap<>();
        map.put("Иванов", "Иван");
        map.put("Петров", "Петр");
        map.put("Сидоров", "Иван");
        map.put("Кузнецов", "Алексей");
        map.put("Смирнов", "Алексей");
        map.put("Попов", "Дмитрий");
        map.put("Васильев", "Дмитрий");
        map.put("Соколов", "Сергей");
        map.put("Михайлов", "Сергей");
        map.put("Новиков", "Иван");
        return map;
    }

    public static int getSameFirstNameCount(Map<String, String> map, String firstName) {
        int count = 0;
        for (Map.Entry<String, String> pair : map.entrySet()) {
            if (pair.getValue().equals(firstName)) {
                count++;
            }
        }
        return count;
    }

    public static int getSameLastNameCount(Map<String, String> map, String lastName) {
        int count = 0;
        for (Map.Entry<String, String> pair : map.entrySet()) {
            if (pair.getKey().equals(lastName)) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Map<String, String> map = createMap();

        int ivanCount = getSameFirstNameCount(map, "Иван");

        int ivanovCount = getSameLastNameCount(map, "Иванов");
    }
}