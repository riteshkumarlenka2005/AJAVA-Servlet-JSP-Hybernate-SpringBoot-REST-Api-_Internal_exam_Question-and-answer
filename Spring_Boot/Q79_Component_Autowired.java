/*
 * Q79. Create a Spring program using @Component and @Autowired.
 */

// ==========================================
// FILE 1: Engine.java (Dependency Component)
// ==========================================

import org.springframework.stereotype.Component;      // Annotation to mark class as Spring bean

@Component                                             // Automatically register as a bean in Application Context
public class Engine {
    public void start() {
        System.out.println("Engine is starting...");
    }
}

// ==========================================
// FILE 2: Car.java (Dependent Component)
// ==========================================

import org.springframework.beans.factory.annotation.Autowired; // Annotation for Dependency Injection
import org.springframework.stereotype.Component;

@Component                                             // Marks Car as a Spring Bean
public class Car {

    @Autowired                                         // Automatically injects the Engine bean 
    private Engine engine;                             // This is "Field Injection"

    public void drive() {
        engine.start();                                // Use the injected bean
        System.out.println("Car is driving.");
    }
}

// ==========================================
// FILE 3: AppConfig.java (Configuration)
// ==========================================

import org.springframework.context.annotation.ComponentScan; // Scans package for @Component
import org.springframework.context.annotation.Configuration;

@Configuration                                         // Marks this as a configuration class
@ComponentScan(basePackages = "com.example")          // Spring will search this package for beans
public class AppConfig {
    // No explicit @Bean definitions are needed due to @ComponentScan
}

// ==========================================
// FILE 4: MainApp.java (Execution)
// ==========================================

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {

        // Initialize Spring IoC Container using the config class
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Retrieve the Car bean from the Spring container
        Car myCar = context.getBean(Car.class);

        // Invoke business method
        myCar.drive();
    }
}

// ==========================================
// OUTPUT:
// ==========================================
/*
 * Console Output:
 * Engine is starting...
 * Car is driving.
 *
 * Explanation:
 * - @Component: Tells Spring to manage this class instance (a "bean").
 * - @Autowired: Directs Spring to automatically provide the required dependency (Engine) to the dependent class (Car).
 * - Field Injection: The @Autowired is placed directly on the field (private Engine engine).
 */
