package springboot.demo_ss07.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class StockRequestDTO {
    @NotBlank(message = "SKU cannot be blank")
    private String sku;

    @Positive(message = "Quantity must be positive")
    private Integer quantity;
}
