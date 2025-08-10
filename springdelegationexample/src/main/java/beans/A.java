package beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Component
public class A {

    @Autowired
    private B b; // Spring injects a CGLIB proxy of B, not the actual B instance

    @Autowired
    private A a; // Spring injects a CGLIB proxy of A (self-injection), not 'this' reference

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void m1() {
        // CASE 1: External call through proxy - NEW TRANSACTION CREATED
        // b is a CGLIB proxy (EnhancerBySpringCGLIB$$...) that intercepts method calls
        // The proxy applies transaction management before delegating to the actual B
        // instance
        b.m2(); // ✅ Creates new transaction because we're calling through Spring proxy

        // CASE 2: Internal call - NO NEW TRANSACTION (bypasses proxy)
        // 'this' refers to the actual A instance, not the Spring proxy
        // Internal method calls bypass Spring's proxy mechanism entirely
        // Transaction annotations are ignored for internal calls
        this.m2(); // ❌ No new transaction - direct method call bypasses AOP proxy

        // CASE 3: External call through injected proxy - NEW TRANSACTION CREATED
        // 'a' is the Spring-injected CGLIB proxy of A (same class but different
        // instance)
        // Even though it's the same class, we're calling through the proxy
        a.m2(); // ✅ Creates new transaction because we're calling through Spring proxy

        // Print class types to demonstrate proxy vs actual instances:
        System.out.println(b.getClass()); // EnhancerBySpringCGLIB$$... (CGLIB proxy of B)
        System.out.println(this.getClass()); // beans.A (actual A instance)
        System.out.println(a.getClass()); // EnhancerBySpringCGLIB$$... (CGLIB proxy of A)

        /*
         * KEY CONCEPT: Spring AOP Proxy Delegation
         * - Spring creates CGLIB proxies for @Transactional classes
         * - Proxies intercept method calls to apply cross-cutting concerns
         * (transactions, security, etc.)
         * - 'this' = actual instance (no proxy interception)
         * - @Autowired fields = Spring-managed proxies (proxy interception enabled)
         * - Only calls THROUGH proxies trigger @Transactional behavior
         */
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void m2() {
        // This method will only start a new transaction when called through a Spring
        // proxy
        // Internal calls via 'this.m2()' will not trigger transaction management
    }
}
