package main;

public class Example1 {

    public static void main(String[] args) {
        final int x;

        x = 10;
    }

    void m(final int x) {
        // here
        // x = 10;
        // value 10
        }
    }
    // The variable 'x' is declared as final, meaning it cannot be reassigned.
    // The method 'm' takes a final parameter 'x', which also cannot be reassigned within the method.
    // The final keyword ensures that the variable or parameter cannot be changed after its initial assignment.
    // This is useful for constants or when you want to ensure that a value remains unchanged throughout its scope.
    // The final keyword can be applied to variables, parameters, methods, and classes in Java.
    // In this example, the variable 'x' is assigned a value of 10 and cannot be changed later.
// The method 'm' demonstrates that the parameter 'x' is also final, meaning it cannot be reassigned within the method.
// so can i call m on main method ?
// yes 
// but how it's not a static method?!
// no it's not a static method because it's not in a static context
// it's not a static method because it's not a static context
