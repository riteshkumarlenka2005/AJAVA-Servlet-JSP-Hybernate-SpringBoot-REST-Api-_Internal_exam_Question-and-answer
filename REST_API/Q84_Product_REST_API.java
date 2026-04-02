/*
 * Q84. Develop a Spring Boot Product REST API with fields: id, name, category, price, stock.
 *      Implement APIs for add, view all, filter by category, and delete product 
 *      using Spring Data JPA, Lombok, and constructor injection. 
 *      Handle product not found case.
 */

// ==========================================
// FILE 1: Product.java (Entity with Lombok)
// ==========================================

import lombok.*;                                      // Import Lombok annotations
import javax.persistence.*;

@Entity
@Data                                                  // Generates getters, setters, toString, equals, hashCode
@NoArgsConstructor                                     // Generates default constructor
@AllArgsConstructor                                    // Generates constructor with all fields
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private double price;
    private int stock;
}

// ==========================================
// FILE 2: ProductRepository.java (Repository)
// ==========================================

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Custom query method: finds products by their category
    List<Product> findByCategory(String category);
}

// ==========================================
// FILE 3: ProductController.java (REST Controller)
// ==========================================

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository productRepository; // Final field for constructor injection

    // Q84: Constructor Injection (Best practice)
    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // 1. Add Product (POST /api/products)
    @PostMapping("/")
    public Product addProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }

    // 2. View All Products (GET /api/products)
    @GetMapping("/")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 3. Filter by Category (GET /api/products/filter?category=...)
    @GetMapping("/filter")
    public List<Product> filterByCategory(@RequestParam String category) {
        return productRepository.findByCategory(category);
    }

    // 4. Delete Product (DELETE /api/products/{id})
    // Q84: Handle product not found case using ResponseEntity
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        
        // Check if the product exists before deleting
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);          // Delete product
            return ResponseEntity.ok("Product deleted successfully.");
        } else {
            // "Case: Handle product not found"
            return ResponseEntity.status(404).body("Product with ID " + id + " not found!");
        }
    }
}

// ==========================================
// OUTPUT:
// ==========================================
/*
 * Case 1: Add Product (POST /api/products/)
 *   Body: { "name": "Laptop", "category": "Electronics", "price": 50000.0, "stock": 10 }
 *   Output: HTTP 200 OK with the product JSON.
 *
 * Case 2: Filter Product (GET /api/products/filter?category=Electronics)
 *   Output: List of products in the "Electronics" category.
 *
 * Case 3: Delete Product Not Found (DELETE /api/products/99)
 *   Output: HTTP 404 NOT FOUND with body "Product with ID 99 not found!".
 *
 * Explanation:
 * - Lombok @Data: Reduces boilerplate code for getters/setters.
 * - Constructor Injection: Recommended by Spring over @Autowired on fields.
 * - findByCategory(): Custom inquiry provided by Spring Data JPA naming convention.
 * - ResponseEntity<String>: Allows returning custom HTTP status codes (e.g., 404).
 */
