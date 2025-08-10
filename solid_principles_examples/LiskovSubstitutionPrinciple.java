package solid_principles_examples;

/**
 * Liskov Substitution Principle Example
 * 
 * This principle states that objects of a superclass should be replaceable with
 * objects of its subclasses without affecting the correctness of the program.
 */
public class LiskovSubstitutionPrinciple {

    public static void main(String[] args) {
        System.out.println("Example of violating LSP:");
        Rectangle rectangle = new Rectangle(5, 10);
        System.out.println("Area of rectangle: " + getAreaAndPrint(rectangle));

        // This violates LSP because we can't substitute a Square for a Rectangle
        // without breaking the behavior
        Square square = new Square(5);
        System.out.println("Area of square: " + getAreaAndPrint(square));

        System.out.println("\nExample of following LSP:");
        Shape rectangleShape = new RectangleShape(5, 10);
        System.out.println("Area of rectangle shape: " + rectangleShape.calculateArea());

        Shape squareShape = new SquareShape(5);
        System.out.println("Area of square shape: " + squareShape.calculateArea());
    }

    static int getAreaAndPrint(Rectangle r) {
        // This method expects a Rectangle, but if a Square is passed in,
        // its behavior changes unexpectedly
        r.setWidth(5);
        r.setHeight(10);

        System.out.println("Expected width: 5, Actual width: " + r.getWidth());
        System.out.println("Expected height: 10, Actual height: " + r.getHeight());

        return r.getArea();
    }
}

// BAD EXAMPLE: Violating LSP

class Rectangle {
    protected int width;
    protected int height;

    public Rectangle() {
    }

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getArea() {
        return width * height;
    }
}

class Square extends Rectangle {
    public Square() {
    }

    public Square(int size) {
        width = height = size;
    }

    @Override
    public void setWidth(int width) {
        super.setWidth(width);
        super.setHeight(width);
    }

    @Override
    public void setHeight(int height) {
        super.setHeight(height);
        super.setWidth(height);
    }
}

// GOOD EXAMPLE: Following LSP

interface Shape {
    int calculateArea();
}

class RectangleShape implements Shape {
    private int width;
    private int height;

    public RectangleShape(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    @Override
    public int calculateArea() {
        return width * height;
    }
}

class SquareShape implements Shape {
    private int side;

    public SquareShape(int side) {
        this.side = side;
    }

    public void setSide(int side) {
        this.side = side;
    }

    public int getSide() {
        return side;
    }

    @Override
    public int calculateArea() {
        return side * side;
    }
}
