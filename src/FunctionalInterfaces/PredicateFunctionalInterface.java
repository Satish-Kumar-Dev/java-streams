package FunctionalInterfaces;

import java.util.function.Predicate;

public class PredicateFunctionalInterface {
    public static void main(String[] args) {
        //Predicate is an interface which holds one abstract boolean method to check the condition
        //It has "test" method to call the predicate functions
        Predicate<Integer> isEven = x -> x%2 == 0;
        Predicate<String> wordStartsWith = st-> st.toLowerCase().startsWith("r");
        Predicate<String> endsStartsWith = st-> st.toLowerCase().endsWith("a");
        //We can combine both the Predicate functions with and operator and there are so many operations in in Predicate
        Predicate<String> and = wordStartsWith.and(wordStartsWith);
        System.out.println(and.test("Ramya"));
    }
}
