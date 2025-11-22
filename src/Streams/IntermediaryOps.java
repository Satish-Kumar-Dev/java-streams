package Streams;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class IntermediaryOps {
    public static void main(String[] args) {
        /**
         * Intermediary Operations are the one which performs the operations on Streams
         */
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<String > list1 = Arrays.asList("Kumar","Ramya","Posi", "Rohith", "Ramya");
        // 1. filter --> This method is used to filter the stream
        System.out.println(list.stream().filter(x -> x % 2 ==0).count());

        // 2. map --> This method takes the input and provides the same type output by making changes in the collection elements
        System.out.println(list.stream().map(x -> x * 2).toList());

        // 3. sorted --> This method simply sorts the given stream by default or by the given condition
        System.out.println(list1.stream().sorted((x,y) -> x.length() - y.length()).toList());

        // 4. distinct --> This method provides the unique values from the stream
        System.out.println(list1.stream().distinct().toList());

        // 5. iterate with limit and skip --> It provides the infinite stream
        System.out.println(Stream.iterate(1, x -> x + 1).skip(20).limit(100).toList());

        //
    }
}
