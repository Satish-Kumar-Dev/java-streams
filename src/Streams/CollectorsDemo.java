package Streams;

import java.util.*;
import java.util.stream.Collectors;

public class CollectorsDemo {
    public static void main(String[] args) {
        List<String> str = Arrays.asList("Ramya","Kumar","Rohit","Posi","Mamu","Ramya","Kumar");
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);
        // 1. Collecting as List
        System.out.println(str.stream().collect(Collectors.toList()));

        // 2. Collecting as Set
        System.out.println(str.stream().collect(Collectors.toSet()));

        // 3. Collecting to a specific Collection
        System.out.println(str.stream().collect(Collectors.toCollection(() -> new ArrayList<String>())));

        // 4. Joining Strings
        System.out.println(str.stream().map(String::toUpperCase).collect(Collectors.joining(",")));

        // 5. Summarizing Data --> It generates statistical summary of count, max, min, average, sum
        IntSummaryStatistics summary =  list.stream().collect(Collectors.summarizingInt(x -> x));
        System.out.println("Max: " + summary.getMax());
        System.out.println("Average: " + summary.getAverage());
        System.out.println("Min: " + summary.getMin());
        System.out.println("Count: "+ summary.getCount());
        System.out.println("Sum: "+ summary.getSum());

        // 6. Calculating Average
        System.out.println(list.stream().collect(Collectors.averagingInt(x -> x)));

        // 7. Calculating Count
        System.out.println(list.stream().collect(Collectors.counting()));

        // 8. Grouping Elements
        System.out.println(str.stream().collect(Collectors.groupingBy(String::length)));
        System.out.println(str.stream().collect(Collectors.groupingBy(String::length,Collectors.joining(","))));
        System.out.println(str.stream().collect(Collectors.groupingBy(String::length,Collectors.counting())));
        System.out.println(String.valueOf(str.stream().collect(Collectors.groupingBy(String::length, TreeMap::new,Collectors.counting()))));

        // 9. Partitioning Elements --> It partitions the elements into two groups(true or false) based on the predicate
        System.out.println(str.stream().collect(Collectors.partitioningBy(x -> x.length()>4)));

        // 10. mapping and collecting --> applies a mapping function before collecting
        System.out.println(str.stream().collect(Collectors.mapping(String::toUpperCase,Collectors.toList())));

        // Example 1: Collecting names by length
        System.out.println(str.stream().collect(Collectors.groupingBy(String::length)));

        //Example 2: Counting word of occurrences
        System.out.println(str.stream().collect(Collectors.groupingBy(x -> x,Collectors.counting())));

        // Example 3: Partitioning even or odd Numbers
        System.out.println(list.stream().collect(Collectors.partitioningBy(x -> x % 2 == 0)));

        // Example 4: Summing Values
        System.out.println(list.stream().reduce(Integer::sum).get());
        System.out.println(list.stream().collect(Collectors.summarizingInt(x -> x)));

        // Example 5: Creating Map from stream elements
        System.out.println(str.stream().collect(Collectors.toMap(K -> K, V->1, (x,y)-> x+y)));


    }
}
