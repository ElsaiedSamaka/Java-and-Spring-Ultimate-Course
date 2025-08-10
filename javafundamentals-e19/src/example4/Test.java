package example4;

public interface A {

    default void m1() {
        // do smth here
        s1();
        // do smth here
    }

    default void m2() {
        // do smth here
        s1();
        // do smth here
    }

    private static void s1() {
        System.out.println("A");
        System.out.println("B");
    }
}

public class Test {
    public static void main(String[] args) {
        A a = new A() {
        };
        a.m1();
        a.m2();
    }
}