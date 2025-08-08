package vn.edu.stu.shopquanao.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.stu.shopquanao.Models.OrderDetail;

import java.util.List;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Integer> {
    List<OrderDetail> findByOrderOrderId(Integer orderId);
}
