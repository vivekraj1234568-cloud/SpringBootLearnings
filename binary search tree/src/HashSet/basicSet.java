package HashSet;

import java.util.HashSet;

public class basicSet {
    public static void main(String[] args) {
         HashSet<Integer> set= new HashSet<>();
          set.add(20);
           set.add(200);
            set.add(-8);
             set.add(10);
        System.out.println(set);
        System.out.println(set.contains(-8));
        System.out.println(set.contains(66));
        System.out.println(set.size()); // TC = 0(1)
         set.remove(200);
        System.out.println(set);
         set.add(100);
        System.out.println(set);

    }
}
