package FunctionalInterfaces;

import java.util.function.Function;

public class FunctionInterface {
    public static void main(String[] args) {
        //The Function Interface is used to create functions
        // It takes two arguments which are -->
        // //One is the type of argument we are passing and
        // the other is the return type
        // There is a method call "apply" which is used to use those functions
        Function<Integer, Integer> doubleIt = x -> 2*x;
        System.out.println(doubleIt.apply(400));
        Function<Integer,Integer> tripleIt = x -> 3*x;
        //we can combine both tha functions to work one after another
        // "andThen" function is used to call the doubleIt function 1st and passes the arguments to the next function
        Function<Integer,Integer> andThen= doubleIt.andThen(tripleIt);
        System.out.println(andThen.apply(200));
        //"compose" method is the reverse function of the "andThen"
        Function<Integer,Integer> compose= doubleIt.compose(tripleIt);
        System.out.println(compose.apply(200));
    }
}
