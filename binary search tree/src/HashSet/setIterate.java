package HashSet;

import java.util.HashSet;

public class setIterate {
    public static void main(String[] args) {
        HashSet<Integer> set= new HashSet<>();
         set.add(20);
          set.add(200);
           set.add(30);
            set.add(70);
             set.add(19);
              for( int ele:set){
                  System.out.print(ele+" ");
              }
        System.out.println();
               set.clear();
        System.out.println(set);
    }
}
