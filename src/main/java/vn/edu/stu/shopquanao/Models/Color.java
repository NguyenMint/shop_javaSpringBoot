package vn.edu.stu.shopquanao.Models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "mausac")
public class Color {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mausac")
    private int colorId;

    @Column(name = "motamausac", nullable = false, unique = true)
    private String colorDescription;
}