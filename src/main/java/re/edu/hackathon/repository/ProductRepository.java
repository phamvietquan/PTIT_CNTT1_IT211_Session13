package re.edu.hackathon.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import re.edu.hackathon.entity.Product;

public interface ProductRepository extends JpaRepository<Product,Long> {
    Page<Product> findByNameContaining(String keyword, Pageable pageable);
}


