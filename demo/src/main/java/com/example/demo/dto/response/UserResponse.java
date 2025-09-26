package com.example.demo.dto.response;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {

    private String maSinhVien;
    private String hoTen;
    private LocalDate ngaySinh;
    private String gioiTinh;
    private String maLop;
    private String email;
    private String password;
    private String soDienThoai;
    private String diaChi;


}
