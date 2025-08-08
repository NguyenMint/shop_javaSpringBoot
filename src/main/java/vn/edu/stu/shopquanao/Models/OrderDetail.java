package vn.edu.stu.shopquanao.Models;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "chitietdonhang")
public class OrderDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_chitietdonhang")
    private int orderDetailId;

    @ManyToOne
    @JoinColumn(name = "id_donhang", nullable = false)
    private Order order;

    @ManyToOne
    @JoinColumn(name = "id_bienthe", nullable = false)
    private ProductVariant variant;

    @Column(name = "soluong", nullable = false)
    private int quantity;

    @Column(name = "dongia", nullable = false)
    private double unitPrice;

}