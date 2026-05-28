package re.edu.hackathon.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import re.edu.hackathon.dto.request.ProductRequest;
import re.edu.hackathon.dto.response.ProductResponse;
import re.edu.hackathon.service.ProductService;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public Page<ProductResponse> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "id") String sort
    ) {

        return productService.getAll(page, size, keyword, sort);
    }

    @GetMapping("/{id}")
    public ProductResponse    getById(@PathVariable Long id) {

        return productService.getById(id);
    }

    @PostMapping
    public ProductResponse create(
            @Valid @RequestBody ProductRequest request
    ) {

        return productService.create(request);
    }

    @PutMapping("/{id}")
    public ProductResponse update(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest request
    ) {
        return productService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        productService.delete(id);
        return "Xóa thành công";
    }
}
