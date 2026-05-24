package springboot.demo_ss07.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import springboot.demo_ss07.entity.InventoryLog;

public interface InventoryLogRepository extends JpaRepository<InventoryLog, Long> {
}
