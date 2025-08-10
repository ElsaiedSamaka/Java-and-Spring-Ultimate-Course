package main;

public class Example6 {

    public static void main(String[] args) {
        // OCP 11

        // int, char, String, enum

        int x = 50;

        switch (x) {
            case 10:
                System.out.println("x is 10");
                break;
            case 20:
            case 21:
            case 22:
                System.out.println("x is 20");
                break;
            case 30:
                System.out.println("x is 30");
                break;
            default:
                System.out.println("x is unknown");
        }
    }
}
