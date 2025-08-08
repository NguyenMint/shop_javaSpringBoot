package vn.edu.stu.shopquanao.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.stu.shopquanao.Models.Product;
import vn.edu.stu.shopquanao.Models.ProductVariant;

import java.util.List;

public interface ProductVariantRepository extends JpaRepository<ProductVariant, Integer> {
    List<ProductVariant> findByProduct(Product product);
}
