package example1;

public class A1 { // outer

    private int x; // this
    private static int y;

    class A2 { // inner

        void m() {
            A1.this.x = 10; // A1.this / A1.super
        }
    }
    // Static nested classes don't require an instance of the outer class and can't
    // access non-static members of the outer class.

    static class A3 { // static nested
        // A1.this is not accessible here!

        void m() {
            A1.y = 10; // can only access static members of outer class
        }
    }
}
