package beans;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Component
public class B {

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void m2() {
        // This method will always start a new transaction when called from A.m1()
        // because A calls it through the Spring-injected proxy (this.b)
        // The proxy intercepts the call and applies transaction management
    }
}
