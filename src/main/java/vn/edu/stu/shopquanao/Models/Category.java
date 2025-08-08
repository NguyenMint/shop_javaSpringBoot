package vn.edu.stu.shopquanao.Models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Entity
@Data
@Table(name = "danhmucsp")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_danhmucsp")
    private int categoryId;

    @Column(name = "motadanhmuc", nullable = false, unique = true)
    @ToString.Exclude
    private String categoryName;
}
