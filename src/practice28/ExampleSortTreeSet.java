package practice28;

import java.util.Set;
import java.util.TreeSet;

public class ExampleSortTreeSet {
    public static void main(String[] args) {
        Set<String> set = new TreeSet<>();

        set.add("geeks");
        set.add("practice");
        set.add("contribute");
        set.add("ide");

        System.out.println("TreeSet elements in sorted order: " + set);
    }
}
