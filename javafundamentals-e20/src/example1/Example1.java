package example1;

public class Example1 {

    public static void main(String[] args) {
        // Lambda implementation of Instrument interface
        Instrument i = () -> System.out.println(":)");

        i.play(); // Calls the lambda implementation
    }
}
