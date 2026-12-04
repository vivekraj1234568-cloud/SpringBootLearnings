package treeSetAndTreeMap;

import java.util.HashMap;
import java.util.TreeMap;

public class treeMap {
    public static void main(String[] args) {
        TreeMap<String,Integer> map= new TreeMap<>();
        map.put("Vivek",89);
        map.put("rahula" ,34);
        map.put("sachin", 12);
        map.put("roshan", 59);
        map.put("ankit", 55);
         for(String key:map.keySet()){
             System.out.println(key+" "+ map.get(key));

         }
    }
}
