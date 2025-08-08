package vn.edu.stu.shopquanao.Models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_nguoidung")
    private int userId;

    @Column(name = "hoten", nullable = false)
    private String fullName;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "matkhau", nullable = false)
    private String password;

    @Column(name = "sdt", nullable = false, unique = true)
    private String phoneNumber;

    @Column(name = "diachi", nullable = false)
    private String address;

    @Enumerated(EnumType.STRING)
    @Column(name = "phanquyen")
    private Role role = Role.user;

    @Column(name = "ngaytaoTK")
    private LocalDateTime createdAt = LocalDateTime.now();

    public enum Role {
        user, admin
    }
}
