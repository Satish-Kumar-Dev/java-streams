package FunctionalInterfaces;

public class LambdaExpression {
    // Functions Interfaces are the one which has on only one method in the Interface
    // We can call that Interface Methods with Lambda Expressions
    // Below is the example to call a method using Lamda Expression
    Thread thread = new Thread(()->{
        System.out.println("Hello World");
    });
    // If we have a one line return we write Lamda Expression like this
    MathOperation sumOperation = (int a,int b)-> a+b;
}
