package HashMaps;

import java.util.HashMap;

public class basicMap {
    public static void main(String[] args) {
        HashMap<String,Integer> map= new HashMap<>();
         map.put("vivek",89);
          map.put("rahula" ,34);
           map.put("sachin", 12);
           map.put("roshan", 59);
            map.put("ankit", 55);
        System.out.println(map + " "+map.size());
         map.put("rahula",100);
        System.out.println(map + " "+map.size());
         map.put("madhav",55);
        System.out.println(map + " "+map.size());
        System.out.println(map.containsKey("ankit"));
        System.out.println(map.containsValue(55));
        map.remove("madhav");
        System.out.println(map + " "+map.size());
         map.remove("rahula");
        System.out.println(map + " "+map.size());
        System.out.println(map.size());
        System.out.println(map.get("rahula"));
        System.out.println( map.get("ankit" ));
        System.out.println(map.get(12));


    }
}
