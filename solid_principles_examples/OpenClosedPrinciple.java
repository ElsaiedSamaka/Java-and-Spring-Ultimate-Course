package solid_principles_examples;

import java.util.List;
import java.util.ArrayList;

/**
 * Open/Closed Principle Example
 * 
 * This principle states that software entities should be open for extension
 * but closed for modification.
 */
public class OpenClosedPrinciple {

    public static void main(String[] args) {
        // Create some products
        Product apple = new Product("Apple", Color.RED, Size.SMALL);
        Product tree = new Product("Tree", Color.GREEN, Size.LARGE);
        Product house = new Product("House", Color.BLUE, Size.LARGE);

        List<Product> products = List.of(apple, tree, house);

        // BAD approach: We need to modify ProductFilter class each time we want a new
        // filter
        System.out.println("Green products (Old method):");
        ProductFilter productFilter = new ProductFilter();
        productFilter.filterByColor(products, Color.GREEN)
                .forEach(p -> System.out.println(" - " + p.name));

        // GOOD approach: Using the specification pattern to enable filter extension
        // without modification
        System.out.println("\nGreen products (Using OCP):");
        BetterFilter betterFilter = new BetterFilter();
        betterFilter.filter(products, new ColorSpecification(Color.GREEN))
                .forEach(p -> System.out.println(" - " + p.name));

        System.out.println("\nLarge products:");
        betterFilter.filter(products, new SizeSpecification(Size.LARGE))
                .forEach(p -> System.out.println(" - " + p.name));

        System.out.println("\nBlue and Large products:");
        betterFilter.filter(products,
                new AndSpecification<>(
                        new ColorSpecification(Color.BLUE),
                        new SizeSpecification(Size.LARGE)))
                .forEach(p -> System.out.println(" - " + p.name));
    }
}

enum Color {
    RED, GREEN, BLUE
}

enum Size {
    SMALL, MEDIUM, LARGE
}

class Product {
    public String name;
    public Color color;
    public Size size;

    public Product(String name, Color color, Size size) {
        this.name = name;
        this.color = color;
        this.size = size;
    }
}

// BAD approach: We would need to modify this class for every new filter
// criteria
class ProductFilter {
    public List<Product> filterByColor(List<Product> products, Color color) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.color == color) {
                result.add(p);
            }
        }
        return result;
    }

    // If we want size filtering, we need to add a new method - modifying the class!
    public List<Product> filterBySize(List<Product> products, Size size) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.size == size) {
                result.add(p);
            }
        }
        return result;
    }

    // And if we want a combined filter we need to add yet another method!
    public List<Product> filterBySizeAndColor(List<Product> products, Size size, Color color) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.size == size && p.color == color) {
                result.add(p);
            }
        }
        return result;
    }
    // And so on for each new criteria combination...
}

// GOOD approach: Using the specification pattern
interface Specification<T> {
    boolean isSatisfied(T item);
}

interface Filter<T> {
    List<T> filter(List<T> items, Specification<T> spec);
}

class ColorSpecification implements Specification<Product> {
    private Color color;

    public ColorSpecification(Color color) {
        this.color = color;
    }

    @Override
    public boolean isSatisfied(Product item) {
        return item.color == color;
    }
}

class SizeSpecification implements Specification<Product> {
    private Size size;

    public SizeSpecification(Size size) {
        this.size = size;
    }

    @Override
    public boolean isSatisfied(Product item) {
        return item.size == size;
    }
}

class AndSpecification<T> implements Specification<T> {
    private Specification<T> first, second;

    public AndSpecification(Specification<T> first, Specification<T> second) {
        this.first = first;
        this.second = second;
    }

    @Override
    public boolean isSatisfied(T item) {
        return first.isSatisfied(item) && second.isSatisfied(item);
    }
}

class BetterFilter implements Filter<Product> {
    @Override
    public List<Product> filter(List<Product> items, Specification<Product> spec) {
        List<Product> result = new ArrayList<>();
        for (Product item : items) {
            if (spec.isSatisfied(item)) {
                result.add(item);
            }
        }
        return result;
    }
}
