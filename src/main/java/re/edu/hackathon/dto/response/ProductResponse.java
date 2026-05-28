package re.edu.hackathon.dto.response;


import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ProductResponse {
    private Long id;
    private String name;
    private String sku;
    private String description;
    private int quantity;
    private double price;
    private String category;
    private String brand;
    private boolean status;
}
