package com.example.demo.dto.request;

import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserUpdateRequest {
    private String hoTen;
    private LocalDate ngaySinh;
    private String gioiTinh;
    private String maLop;
    private String email;
    private String password;
    @Pattern(regexp = "\\d{10,15}", message = "Số điện thoại phải từ 10-15 chữ số")
    private String soDienThoai;
    private String diaChi;
}
