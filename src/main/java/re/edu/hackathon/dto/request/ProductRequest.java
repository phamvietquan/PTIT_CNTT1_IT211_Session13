package re.edu.hackathon.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequest {
    @NotBlank(message = "Name không được để trống")
    private String name;
    @NotBlank(message = "SKU không được để trống")
    private String sku;
    private String description;
    @Positive(message = "Quantity phải > 0")
    private int quantity;
    @Positive(message = "Price phải > 0")
    private double price;
    private String category;
    private String brand;
    private boolean status;
}
