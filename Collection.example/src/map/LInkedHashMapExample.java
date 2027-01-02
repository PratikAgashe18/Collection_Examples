package map;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LInkedHashMapExample {
    static void main(String[] args) {
        Map<Integer,String> map1=new LinkedHashMap<>();
        map1.put(101,"Pratik");
        map1.put(102,"kartik");
        map1.put(103,"Ashish");
        map1.put(104,"Rahul");
        map1.put(105,"Tejas");
        map1.put(null,"Bhavesh");
        map1.put(106,"Varsha");
        map1.put(101,"Pooja");
        map1.put(107,"Govind");

        System.out.println("Map is:"+map1);
        map1.remove(105);
        System.out.println("Updated map:"+map1);

        System.out.println("Traversing the map:");

        for (Map.Entry m1: map1.entrySet()){
            System.out.println(m1.getKey()+"---"+m1.getValue());
        }
    }
}
