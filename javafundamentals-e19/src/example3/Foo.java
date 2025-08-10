package example3;

public class Foo extends Bar implements A, B {

}

public class Test {
    public static void main(String[] args) {
        Foo foo = new Foo();
        foo.m();
        // This will call the method m() from class Bar
        // because it is the most specific method that matches the signature of the
    }
}