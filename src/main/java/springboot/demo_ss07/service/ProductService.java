package springboot.demo_ss07.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import springboot.demo_ss07.dto.InventoryStatsDTO;
import springboot.demo_ss07.entity.Product;
import springboot.demo_ss07.repository.ProductRepository;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Transactional
    public void stockIn(String sku, int quantity, String username, String role) {
        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        productRepository.updateStock(sku, quantity);
    }

    @Transactional
    public void stockOut(String sku, int quantity, String username, String role) {
        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        int updatedRows = productRepository.decreaseStock(sku, quantity);
        if (updatedRows == 0) {
            throw new RuntimeException("Not enough stock or product not found");
        }
    }

    public InventoryStatsDTO inspectInventory(String username, String role) {
        List<Product> products = productRepository.findAll();
        long totalQuantity = products.stream().mapToLong(Product::getQuantity).sum();
        double totalValue = products.stream().mapToDouble(p -> p.getQuantity() * p.getPrice()).sum();
        return new InventoryStatsDTO(totalQuantity, totalValue);
    }

    @Transactional
    public void deleteProduct(Long id, String username, String role) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        productRepository.delete(product);
    }
}
