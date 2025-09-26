package com.example.demo.repository;

import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    // Kiểm tra mã sinh viên đã tồn tại chưa
    boolean existsByMaSinhVien(String maSinhVien);
    boolean existsByEmail(String email);
    Optional<User>findByEmail(String email);

}


