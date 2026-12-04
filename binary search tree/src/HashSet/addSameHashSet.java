package HashSet;

import java.util.HashSet;

public class addSameHashSet {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
         set.add(20);
         set.add(50);
         set.add(80);
         set.add(60);
         set.add(10);
        System.out.println(set);
         set.add(20);
         set.add(80);
         set.add(50);
        System.out.println(set);
    }
}
