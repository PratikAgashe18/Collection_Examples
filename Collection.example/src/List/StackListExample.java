package List;

import java.util.Stack;

public class StackListExample {

    static void main(String[] args) {
        Stack<String>stck1=new Stack<>();
        stck1.push("apple");
        stck1.push("Banana");
        stck1.push("Guava");
        stck1.push("Mango");
        stck1.push("null");
        stck1.push("Orange");

        System.out.println("Stack items are:"+stck1);
        stck1.pop();
        System.out.println("after 1st pop:"+stck1);
        stck1.pop();
        System.out.println("after 2nd pop:"+stck1);

        System.out.println("Stack traveres");
        for(String s1:stck1){
            System.out.println(s1);
        }

    }
}
