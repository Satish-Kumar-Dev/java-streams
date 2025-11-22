package FunctionalInterfaces;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerClass {
    public static void main(String[] args) {
        //Consumer is the class that consumes and does not returns anything
        // It has method "accept"
        Consumer<List<Integer>> printList = x -> {
          for(int i: x){
              System.out.println(i);
          }
        };
        List<Integer> list = Arrays.asList(1,2,3,4,5);
        printList.accept(list);
    }
}
