package vn.edu.stu.shopquanao.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "sanpham_bienthe")
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "variantId")
public class ProductVariant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_bienthe")
    private int variantId;

    @ManyToOne
    @JoinColumn(name = "id_sanpham", nullable = false)
    private Product product;

    @ManyToOne
    @JoinColumn(name = "id_mausac", nullable = false)
    private Color color;

    @ManyToOne
    @JoinColumn(name = "id_kichco", nullable = false)
    private Size size;

    @Column(name = "giasp", nullable = false)
    private double price;

    @Column(name = "giakhuyenmai")
    private Double discountPrice;

    @Column(name = "soluongtonkho", nullable = false)
    private int stockQuantity;

    @Column(name = "tinhtrangsp")
    private boolean inStock = true;
}