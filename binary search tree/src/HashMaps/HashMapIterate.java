package HashMaps;

import java.sql.SQLOutput;
import java.util.HashMap;

public class HashMapIterate {
    public static void main(String[] args) {
        HashMap<String,Integer> map= new HashMap<>();
         map.put("raghav",76);
          map.put("Himanshu",89);
           map.put("amritanshu", 45);
            map.put("arushi",67);


         for( String  key:map.keySet()){
              int val= map.get(key);
             System.out.println(key+" "+val);
         }
        System.out.println();
           for(int val: map.values()){
               System.out.println(val);
           }
        System.out.println();

           for(Object pair:map.entrySet()){
               System.out.println(pair);
           }




    }
}
