package vn.edu.stu.shopquanao.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.stu.shopquanao.Models.Order;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}
