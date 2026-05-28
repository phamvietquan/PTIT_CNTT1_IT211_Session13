package re.edu.hackathon.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import re.edu.hackathon.dto.request.ProductRequest;
import re.edu.hackathon.dto.response.ProductResponse;
import re.edu.hackathon.entity.Product;
import re.edu.hackathon.repository.ProductRepository;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public Page<ProductResponse> getAll(int page, int size, String keyword, String sort) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sort).ascending()
        );

        Page<Product> products;

        if (keyword != null && !keyword.isEmpty()) {
            products = productRepository
                    .findByNameContaining(keyword, pageable);
        } else {
            products = productRepository.findAll(pageable);
        }

        return products.map(this::toResponse);
    }

    @Override
    public ProductResponse getById(Long id) {
        return null;
    }

    @Override
    public ProductResponse create(ProductRequest request) {
        return null;
    }

    @Override
    public ProductResponse update(Long id, ProductRequest request) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
    private ProductResponse toResponse(Product product) {

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getSku(),
                product.getDescription(),
                product.getQuantity(),
                product.getPrice(),
                product.getCategory(),
                product.getBrand(),
                product.isStatus()
        );
    }
}
