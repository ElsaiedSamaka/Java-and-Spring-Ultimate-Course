package main;

public class Foo {

    int x;
    static int y;
    final static int z;
    final int w;

    // static initializer, it runs once when the class is loaded
    static {
        z = 10;
    }

    // instance initializer, it runs once per instance
    {
        w = 50;
    }

}
