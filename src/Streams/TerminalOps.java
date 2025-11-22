package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TerminalOps {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<String > list1 = Arrays.asList("Kumar","Ramya","Posi", "Rohith", "Ramya");
        /* 1. collect --> This method collects the stream into a list.
        *  We can use collect.(Collectors.aslist())
        *  or
        *  .toList() method which does the same thing
        */
        System.out.println(list.stream().map(x -> x*3).toList());

        // 2. foreach -> It's like a foreach loop
        list1.stream().forEach(System.out::println);

        // 3. reduce --> Combine the elements to produces a single value
        // It returns a Optional Object so we need to use get method to get the value
        System.out.println(list.stream().reduce(Integer::sum).get());

        // 4. count --> It is used to count the variables in a stream
        System.out.println(list.stream().filter(x -> x % 2 !=0).count());

        // 5. anyMatch, allMatch, noneMatch --> These methods are used to get the boolean values according to the condition
        System.out.println(list1.stream().anyMatch(x-> x.endsWith("r")));
        System.out.println(list1.stream().noneMatch(x -> x.endsWith("i")));
        System.out.println(list1.stream().allMatch(x -> x.length() > 3));

        // 6. findFirst and findAny --> These are used to find the elements in the collection
        System.out.println(list1.stream().findAny().get());
    }
}
