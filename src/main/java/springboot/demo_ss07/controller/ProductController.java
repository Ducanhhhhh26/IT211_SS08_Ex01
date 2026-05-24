package springboot.demo_ss07.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import springboot.demo_ss07.dto.InventoryStatsDTO;
import springboot.demo_ss07.dto.StockRequestDTO;
import springboot.demo_ss07.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/stock-in")
    public ResponseEntity<String> stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequestDTO request) {
        productService.stockIn(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok("Stock imported successfully.");
    }

    @PostMapping("/stock-out")
    public ResponseEntity<String> stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequestDTO request) {
        productService.stockOut(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok("Stock exported successfully.");
    }

    @GetMapping("/inspect")
    public ResponseEntity<InventoryStatsDTO> inspect(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {
        return ResponseEntity.ok(productService.inspectInventory(username, role));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @PathVariable Long id) {
        productService.deleteProduct(id, username, role);
        return ResponseEntity.ok("Product deleted successfully.");
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
