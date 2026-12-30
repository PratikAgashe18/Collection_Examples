package Set;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetExample {
    static void main(String[] args) {
        Set<Integer> set1=new TreeSet<>();
        set1.add(22);
        set1.add(34);
        set1.add(67);
//        set1.add(null);
        set1.add(-23);
        set1.add(26);
        set1.add(90);
        set1.add(22);
        set1.add(10);

        System.out.println("HashSet is :"+set1);

        set1.remove(26);
        System.out.println("Updated HashSet is :"+set1);


        System.out.println("Traverse Set after");
        for(Integer s1:set1){
            System.out.println(s1);
        }

    }
}
