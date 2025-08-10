package solid_principles_examples;

/**
 * This class demonstrates all SOLID principles together and
 * provides a main method to run all examples.
 */
public class SolidPrinciplesDemo {

    public static void main(String[] args) {
        System.out.println("===== SOLID PRINCIPLES DEMONSTRATION =====\n");

        System.out.println("===== 1. SINGLE RESPONSIBILITY PRINCIPLE =====");
        System.out.println("Each class should have only one responsibility and reason to change.");
        System.out
                .println("Example: Journal class manages entries while PersistenceManager handles saving to files.\n");
        SingleResponsibilityPrinciple.main(args);

        System.out.println("\n===== 2. OPEN/CLOSED PRINCIPLE =====");
        System.out.println("Software entities should be open for extension but closed for modification.");
        System.out.println("Example: BetterFilter can accept any Specification without modifying its code.\n");
        OpenClosedPrinciple.main(args);

        System.out.println("\n===== 3. LISKOV SUBSTITUTION PRINCIPLE =====");
        System.out.println(
                "Objects of a superclass should be replaceable with objects of its subclasses without breaking the application.");
        System.out.println(
                "Example: Square should not extend Rectangle as it violates behavior; using Shape interface instead.\n");
        LiskovSubstitutionPrinciple.main(args);

        System.out.println("\n===== 4. INTERFACE SEGREGATION PRINCIPLE =====");
        System.out.println("Clients should not be forced to depend on interfaces they do not use.");
        System.out.println(
                "Example: Separate interfaces for printing, scanning, and faxing instead of one big interface.\n");
        InterfaceSegregationPrinciple.main(args);

        System.out.println("\n===== 5. DEPENDENCY INVERSION PRINCIPLE =====");
        System.out.println(
                "High-level modules should not depend on low-level modules. Both should depend on abstractions.");
        System.out.println("Example: LightSwitch depends on SwitchableDevice interface, not directly on LightBulb.\n");
        DependencyInversionPrinciple.main(args);
    }
}
