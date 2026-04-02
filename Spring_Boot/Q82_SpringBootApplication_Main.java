/*
 * Q82. Write a Spring Boot main class to start an application. 
 *      Explain the purpose of @SpringBootApplication and embedded server.
 */

// ==========================================
// FILE: MySpringBootApplication.java
// ==========================================

import org.springframework.boot.SpringApplication;       // Class used to bootstrap a Spring application
import org.springframework.boot.autoconfigure.SpringBootApplication; // Core annotation

@SpringBootApplication                                 // Combining three key annotations
public class MySpringBootApplication {

    public static void main(String[] args) {
        
        // Starts the Spring Boot application
        // 1. Launches the Spring Application Context
        // 2. Starts the embedded web server (e.g., Tomcat)
        SpringApplication.run(MySpringBootApplication.class, args);
        
        System.out.println("Spring Boot Application started successfully!");
    }
}

// ==========================================
// Q82 EXPLANATION: @SpringBootApplication
// ==========================================
/*
 * The @SpringBootApplication annotation is a convenience annotation 
 * that combines three essential annotations:
 *
 * 1. @Configuration: Tags the class as a source of bean definitions.
 * 2. @EnableAutoConfiguration: Tells Spring Boot to automatically 
 *    configure your application based on the dependencies (JARs) 
 *    you have added (e.g., if H2 is on the classpath, it configures H2).
 * 3. @ComponentScan: Directs Spring to look for other components, 
 *    configurations, and services in the same package (and sub-packages) 
 *    to register them as beans.
 */

// ==========================================
// Q82 EXPLANATION: Embedded Server
// ==========================================
/*
 * What is an Embedded Server?
 * Unlike traditional Java web applications that require a separate 
 * server installation (like a standalone Apache Tomcat or JBoss), 
 * Spring Boot includes the server "inside" the application (JAR/WAR).
 *
 * Purpose & Benefits:
 * 1. Simplicity: You don't need to install or configure an external server.
 * 2. Portability: The application (and its server) can run anywhere 
 *    on any machine that has Java installed.
 * 3. Faster Development: No time-consuming deployments to external servers.
 * 4. Ease of Deployment: You can run the app using "java -jar your-app.jar".
 *
 * Default Embedded Server: Apache Tomcat
 */

// ==========================================
// OUTPUT:
// ==========================================
/*
 * Console Output:
 *   .   ____          _            __ _ _
 *  /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
 * ( ( )___ | '_ | '_| | '_ \/ _` | \ \ \ \
 *  \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
 *   '  |____| .__|_| |_|_| |_\__, | / / / /
 *  =========|_|==============|___/=/_/_/_/
 *  :: Spring Boot ::                (v3.x.x)
 *
 * Starting MySpringBootApplication using Java...
 * Tomcat started on port(s): 8080 (http)...
 * Spring Boot Application started successfully!
 */
