package example1;

/**
 * Class B implements the marker interface A.
 * 
 * By implementing interface A, instances of class B will:
 * 1. Pass type checking when cast to A
 * 2. Return true when checked with the 'instanceof A' operator
 * 3. Be accepted by methods that require parameters of type A
 * 
 * This relationship is used in Example1.java to demonstrate
 * how the instanceof operator works with interfaces.
 */
public class B implements A {
    // No implementation is needed since A is a marker interface
    // with no methods to implement
}
