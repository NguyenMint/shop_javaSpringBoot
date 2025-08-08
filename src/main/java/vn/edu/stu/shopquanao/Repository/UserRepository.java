package vn.edu.stu.shopquanao.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.stu.shopquanao.Models.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmailAndPassword(String password, String s);
}
