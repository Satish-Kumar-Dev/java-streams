package Streams;

import java.util.Arrays;
import java.util.List;

public class Streams {
    public static void main(String[] args) {
        /**Streams contains 3 parts
         * 1. Source --> Collections
         * 2. Intermediate Operations
         * 3. Terminal Operations
         * Streams won't be executed until the Terminal Operations are executed until then they won't create output
        **/
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);
        System.out.println(list.stream().map(x-> x*2).toList());
    }
}
