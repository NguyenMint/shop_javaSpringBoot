package vn.edu.stu.shopquanao.Models;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Entity
@Data
@Table(name = "sanpham")
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "productId")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sanpham")
    private int productId;

    @Column(name = "tensp", nullable = false, unique = true)
    private String productName;

    @Column(name = "motasp")
    private String description;

    @Column(name = "url_anhsp", nullable = false)
    private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "id_danhmucsp", nullable = false)
    private Category category;

    @OneToMany(mappedBy = "product", fetch = FetchType.EAGER)
    @ToString.Exclude
    private List<ProductVariant> variants;
}