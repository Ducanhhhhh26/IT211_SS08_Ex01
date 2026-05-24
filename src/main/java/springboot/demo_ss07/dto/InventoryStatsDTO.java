package springboot.demo_ss07.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class InventoryStatsDTO {
    private long totalQuantity;
    private double totalValue;
}
