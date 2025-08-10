package example1;

/**
 * This is a marker interface, which is an interface with no methods or constants.
 * Marker interfaces are used to "mark" a class as having a certain property or capability.
 * 
 * In Java, common examples of marker interfaces include:
 * - java.io.Serializable
 * - java.lang.Cloneable
 * - java.util.RandomAccess
 * 
 * The main purpose is to provide runtime type information that can be checked
 * using the 'instanceof' operator, as demonstrated in Example1.java.
 */
public interface A {
    // This interface doesn't declare any methods
    // It's used purely for type checking purposes
}
