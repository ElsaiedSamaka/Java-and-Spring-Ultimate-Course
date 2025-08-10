package example1;

/**
 * This class demonstrates the use of the 'instanceof' operator in Java.
 * The 'instanceof' operator checks if an object is an instance of a specific class
 * or if it implements a specific interface.
 * 
 * In this example, we're checking if an object of class B is also an instance of interface A.
 */
public class Example1 {

    public static void main(String[] args) {
        // Create a new instance of class B
        B b = new B();

        // Check if the object 'b' is an instance of interface A
        // Since class B implements interface A, this condition will be true
        if (b instanceof A) {
            // This message will be printed because 'b' is an instance of A
            System.out.println("A");
        }
    }
}
