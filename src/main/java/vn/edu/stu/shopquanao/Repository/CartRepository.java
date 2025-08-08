package vn.edu.stu.shopquanao.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.stu.shopquanao.Models.Cart;
import vn.edu.stu.shopquanao.Models.ProductVariant;

import java.util.List;

public interface CartRepository extends JpaRepository<Cart, Integer> {
    List<Cart> findByVariant(ProductVariant productVariant);
}
