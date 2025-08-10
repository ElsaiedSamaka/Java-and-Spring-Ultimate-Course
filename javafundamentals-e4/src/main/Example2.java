package main;

public class Example2 {

    public static void main(String[] args) {
        Cat c1 = new Cat("Tom", 10); // A
        Cat c2 = new Cat("Tom", 10); // B
        Cat c3 = new Cat("Saied", 19); // C
        Cat c4 = c1; // ?? D

        // == !=

        boolean b1 = c1 == c2; // false yeah because c1 and c2 are different objects
        boolean b2 = c1 != c2; // true of course because c1 and c2 are different objects

        System.out.println(b1);
        System.out.println(b2);
        System.out.println(c4); // will print the memory address of c1
    }
}

class Cat {

    String name;
    int age;

    Cat(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
