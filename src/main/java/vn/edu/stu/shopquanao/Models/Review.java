package vn.edu.stu.shopquanao.Models;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "danhgia")
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_danhgia")
    private int reviewId;

    @ManyToOne
    @JoinColumn(name = "id_sanpham", nullable = false)
    private Product product;

    @ManyToOne
    @JoinColumn(name = "id_nguoidung", nullable = false)
    private User user;

    @Column(name = "danhgia")
    private int rating;

    @Column(name = "binhluan")
    private String comment;

    @Column(name = "ngaydanhgia")
    private LocalDateTime reviewDate = LocalDateTime.now();
}