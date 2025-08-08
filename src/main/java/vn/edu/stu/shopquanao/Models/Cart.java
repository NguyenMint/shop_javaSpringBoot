package vn.edu.stu.shopquanao.Models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "giohang")
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_giohang")
    private int cartId;

    @ManyToOne
    @JoinColumn(name = "id_nguoidung", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "id_bienthe", nullable = false)
    private ProductVariant variant;

    @Column(name = "soluongsanpham", nullable = false)
    private int quantity;
}