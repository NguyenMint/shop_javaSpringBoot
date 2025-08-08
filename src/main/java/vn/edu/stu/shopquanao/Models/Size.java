package vn.edu.stu.shopquanao.Models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "kichco")
public class Size {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_kichco")
    private int sizeId;

    @Column(name = "motakichco", nullable = false, unique = true)
    private String sizeDescription;
}