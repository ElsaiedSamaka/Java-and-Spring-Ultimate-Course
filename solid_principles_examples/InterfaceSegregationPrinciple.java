package solid_principles_examples;

/**
 * Interface Segregation Principle Example
 * 
 * This principle states that clients should not be forced to depend on
 * interfaces they do not use. It's better to have multiple specific interfaces
 * rather than one general-purpose interface.
 */
public class InterfaceSegregationPrinciple {

    public static void main(String[] args) {
        System.out.println("Interface Segregation Principle Example\n");

        // Bad approach: Classes are forced to implement methods they don't need
        OldPrinter printer = new OldPrinter();
        printer.print("Test document"); // Works fine

        try {
            printer.scan("Test document"); // Not supported but implemented
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Good approach: Classes only implement the interfaces they need
        ModernPrinter modernPrinter = new ModernPrinter();
        modernPrinter.print("Test document");
        modernPrinter.scan("Test document");

        SimplePrinter simplePrinter = new SimplePrinter();
        simplePrinter.print("Test document");
    }
}

// BAD APPROACH: One large interface that forces classes to implement methods
// they don't need

interface MultiFunctionMachine {
    void print(String document);

    void scan(String document);

    void fax(String document);
}

class OldPrinter implements MultiFunctionMachine {
    @Override
    public void print(String document) {
        System.out.println("Printing: " + document);
    }

    @Override
    public void scan(String document) {
        // This printer doesn't support scanning
        throw new UnsupportedOperationException("This printer cannot scan!");
    }

    @Override
    public void fax(String document) {
        // This printer doesn't support faxing
        throw new UnsupportedOperationException("This printer cannot fax!");
    }
}

// GOOD APPROACH: Segregated interfaces

interface Printer {
    void print(String document);
}

interface Scanner {
    void scan(String document);
}

interface FaxMachine {
    void fax(String document);
}

class SimplePrinter implements Printer {
    @Override
    public void print(String document) {
        System.out.println("Printing: " + document);
    }
}

class ModernPrinter implements Printer, Scanner {
    @Override
    public void print(String document) {
        System.out.println("Printing: " + document);
    }

    @Override
    public void scan(String document) {
        System.out.println("Scanning: " + document);
    }
}

class AllInOnePrinter implements Printer, Scanner, FaxMachine {
    @Override
    public void print(String document) {
        System.out.println("Printing: " + document);
    }

    @Override
    public void scan(String document) {
        System.out.println("Scanning: " + document);
    }

    @Override
    public void fax(String document) {
        System.out.println("Faxing: " + document);
    }
}
