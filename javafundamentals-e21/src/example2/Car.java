package example2;

public class Car {

    private int x; // private field of outer class

    public class Engine { // inner class

        public void run() {
            Car.this.x++; // can access private fields of Car using Car.this
        }

    }

    public int getX() {
        return x;
    }
}
