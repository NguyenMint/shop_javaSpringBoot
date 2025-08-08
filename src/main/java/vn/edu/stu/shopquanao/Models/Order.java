package vn.edu.stu.shopquanao.Models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "donhang")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_donhang")
    private int orderId;

    @ManyToOne
    @JoinColumn(name = "id_nguoidung", nullable = false)
    private User user;

    @Column(name = "ngaydathang")
    private LocalDateTime orderDate = LocalDateTime.now();

    @Column(name = "tongsoltien")
    private double totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "tinhtrangdon")
    private OrderStatus status = OrderStatus.CHO_XU_LY;

    // Các trường mới từ thanh toán
    @Enumerated(EnumType.STRING)
    @Column(name = "phuongthucthanhtoan")
    private PaymentMethod paymentMethod;

    @Column(name = "ngaythanhtoan")
    private LocalDateTime paymentDate = LocalDateTime.now();

    @Column(name = "sotienthanhtoan")
    private Double paymentAmount;

    public enum OrderStatus {
        CHO_XU_LY, DANG_GIAO, HOAN_THANH, DA_HUY
    }

    public enum PaymentMethod {
        TIEN_MAT, CHUYEN_KHOAN, THE_TIN_DUNG
    }
}