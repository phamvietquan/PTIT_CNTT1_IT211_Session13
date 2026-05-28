package re.edu.hackathon.service;


import org.springframework.data.domain.Page;
import re.edu.hackathon.dto.request.ProductRequest;
import re.edu.hackathon.dto.response.ProductResponse;

public    interface ProductService {

    Page<ProductResponse> getAll(
            int page,
            int size,
            String keyword,
            String sort
    );

    ProductResponse getById(Long id);

    ProductResponse create(ProductRequest request);

    ProductResponse update(Long id, ProductRequest request);

    void delete(Long id);
}
