package example2;

public class Example2 {

    public static void main(String[] args) {
        // To instantiate an inner class, you need an instance of the outer class:
        // Car.Engine e = new Car.Engine(); // DOES NOT COMPILE
        Car c = new Car(); // first create outer class instance
        Car.Engine e = c.new Engine(); // then create inner class instance using outer.new


        e.run(); // Calling run() increments x
        e.run();
        e.run();

        System.out.println(c.getX()); // 3 - x was incremented three times
    }
}
