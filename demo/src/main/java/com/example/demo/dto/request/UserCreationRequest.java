package com.example.demo.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserCreationRequest {

    @Size(min=5,message = "USERNAME_INVLID")
    @NotBlank
    private String maSinhVien;
    @NotBlank
    private String hoTen;
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate ngaySinh;
    @NotBlank
    private String gioiTinh;
    @NotBlank
    private String maLop;
    @Email
    private String email;
    @NotBlank
    private String password;
    @Pattern(regexp = "\\d{10,15}", message = "Số điện thoại phải từ 10-15 chữ số")
    @NotBlank
    private String soDienThoai;
    @NotBlank
    private String diaChi;
}
