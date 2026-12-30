package List;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class LinkedLIstExample {
    static void main(String[] args) {
        List<Integer> list1 = new LinkedList<>();
        //store any kind of data
        List<?> list2 = new LinkedList<>();
        List<Object> list3 = new LinkedList<>();

        list1.add(23);
        list1.add(45);
        list1.add(0);
//        list1.add(null);
        list1.add(46);
        list1.add(78);
        list1.add(-19);
        list1.add(-2);
//        list1.add(null);
        list1.add(90);

        list1.add(89);
        int a = 50;
        list1.add(a);
        System.out.println("List 1 is:" + list1);

        list1.remove(3);
        System.out.println(" updated List1 is:" + list1);
        System.out.println(" updated List1 size is:" + list1.size());

        System.out.println(" updated List1 get 1st element is:" + list1.get(1));
        System.out.println(" updated List1 get 2nd element is:" + list1.get(2));

        Collections.sort(list1);
        System.out.println("List1 in ascending order:" + list1);
        Collections.sort(list1, Collections.reverseOrder());
        System.out.println("List1 in Decending order:" + list1);

        System.out.println("Traverse using foreach loop");
        for (Integer l1 : list1) {
            System.out.println(l1);
        }
    }
}