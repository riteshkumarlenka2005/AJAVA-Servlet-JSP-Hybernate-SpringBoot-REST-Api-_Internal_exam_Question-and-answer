/*
 * Q80. Write a Spring program to demonstrate setter injection.
 * Q81. Write a Spring program using constructor injection.
 */

// ==========================================
// FILE 1: PaymentMethod.java (Dependency)
// ==========================================

import org.springframework.stereotype.Component;

@Component
public class PaymentMethod {
    public void pay() {
        System.out.println("Processing payment via Credit Card...");
    }
}

// ==========================================
// FILE 2: OrderServiceSetter.java (Q80: Setter Injection)
// ==========================================

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service                                               // Maps this class as a Service Bean
public class OrderServiceSetter {

    private PaymentMethod paymentMethod;

    // Default constructor
    public OrderServiceSetter() {}

    // Q80: Setter Injection
    // The dependency is provided via a setter method.
    // Recommended when dependencies are optional or can change over time.
    @Autowired
    public void setPaymentMethod(PaymentMethod paymentMethod) {
        System.out.println("Payment method injected via SETTER.");
        this.paymentMethod = paymentMethod;
    }

    public void checkout() {
        paymentMethod.pay();
    }
}

// ==========================================
// FILE 3: OrderServiceConstructor.java (Q81: Constructor Injection)
// ==========================================

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceConstructor {

    private final PaymentMethod paymentMethod;         // Can be declared 'final'

    // Q81: Constructor Injection
    // The dependency is provided during object creation.
    // Recommended for mandatory dependencies; ensures immutable objects.
    @Autowired
    public OrderServiceConstructor(PaymentMethod paymentMethod) {
        System.out.println("Payment method injected via CONSTRUCTOR.");
        this.paymentMethod = paymentMethod;
    }

    public void checkout() {
        paymentMethod.pay();
    }
}

// ==========================================
// FILE 4: MainApp.java (Execution)
// ==========================================

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Q80: Test Setter Injection
        OrderServiceSetter service1 = context.getBean(OrderServiceSetter.class);
        service1.checkout();

        System.out.println("---");

        // Q81: Test Constructor Injection
        OrderServiceConstructor service2 = context.getBean(OrderServiceConstructor.class);
        service2.checkout();

        context.close();
    }
}

// ==========================================
// OUTPUT:
// ==========================================
/*
 * Console Output:
 * Payment method injected via SETTER.
 * Processing payment via Credit Card...
 * ---
 * Payment method injected via CONSTRUCTOR.
 * Processing payment via Credit Card...
 *
 * Explanation:
 * - Setter Injection: Uses setXxx() methods to provide dependencies. Useful for optional dependencies.
 * - Constructor Injection: Uses the class constructor to provide dependencies. Best practice for mandatory dependencies.
 */
