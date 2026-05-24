package springboot.demo_ss07.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import springboot.demo_ss07.entity.InventoryLog;
import springboot.demo_ss07.repository.InventoryLogRepository;
import java.time.LocalDateTime;

@Aspect
@Component
public class InventoryAspect {

    @Autowired
    private InventoryLogRepository logRepository;

    @Before(value = "execution(* springboot.demo_ss07.service.ProductService.deleteProduct(..)) && args(id, username, role)", argNames = "id,username,role")
    public void securityCheck(Long id, String username, String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new SecurityException("Access denied: User " + username + " is not an ADMIN");
        }
    }

    @AfterReturning(value = "execution(* springboot.demo_ss07.service.ProductService.stockIn(..)) && args(sku, quantity, username, role)", argNames = "sku,quantity,username,role")
    public void logStockIn(String sku, int quantity, String username, String role) {
        logActivity(username, "Stock In", quantity, sku);
    }

    @AfterReturning(value = "execution(* springboot.demo_ss07.service.ProductService.stockOut(..)) && args(sku, quantity, username, role)", argNames = "sku,quantity,username,role")
    public void logStockOut(String sku, int quantity, String username, String role) {
        logActivity(username, "Stock Out", quantity, sku);
    }

    private void logActivity(String username, String action, int quantity, String sku) {
        String detail = String.format("User: [%s] performed [%s] successfully on SKU [%s]. Quantity changed: [%d]", username, action, sku, quantity);
        InventoryLog log = new InventoryLog(null, LocalDateTime.now(), username, action, detail);
        logRepository.save(log);
    }

    @Around(value = "execution(* springboot.demo_ss07.service.ProductService.inspectInventory(..))")
    public Object trackPerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long end = System.currentTimeMillis();
            System.out.println("Execution of inspectInventory took " + (end - start) + " ms");
        }
    }
}
