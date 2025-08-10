package example1;

public class B extends A { // is-A

    void m() {
        super.m(); // calls A's m()
        System.out.println("B");
    }

}
