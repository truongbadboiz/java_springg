package com.example.demo.controller;

import com.example.demo.dto.request.ApiResponse;

import com.example.demo.dto.request.UserCreationRequest;
import com.example.demo.dto.request.UserUpdateRequest;
import com.example.demo.dto.response.UserResponse;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Past;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // Lấy danh sách tất cả sinh viên
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }



    // Lấy sinh viên theo maSinhVien
    @GetMapping("/{maSinhVien}")
    UserResponse getUser(@PathVariable("maSinhVien") String maSinhVien)
        {
            return userService.getUserById(maSinhVien);
        };

    // Tạo sinh viên mới, ID từ request body
    @PostMapping
    public ApiResponse<User> createUser(@RequestBody @Valid UserCreationRequest request) {
      ApiResponse<User> apiResponse = new ApiResponse<>();
      apiResponse.setResult(userService.createUser(request));
      return apiResponse;
    }

    // Tạo sinh viên mới, ID từ path variable (override nếu body có khác)
    @PostMapping("/{maSinhVien}")
    public ResponseEntity<User> createUserWithId(
            @PathVariable String maSinhVien,
            @Valid @RequestBody UserCreationRequest request
    ) {
        request.setMaSinhVien(maSinhVien);
        User saved = userService.createUser(request);
        return ResponseEntity
                .created(URI.create("/api/v1/users/" + saved.getMaSinhVien()))
                .body(saved);
    }

    // Cập nhật thông tin sinh viên
    @PutMapping("/{maSinhVien}")
    UserResponse updateUser(@PathVariable String maSinhVien, @RequestBody UserUpdateRequest request)
    {
        return userService.updateUser(maSinhVien,request);
    }

    // Xóa sinh viên
    @DeleteMapping("/{maSinhVien}")
    public ResponseEntity<Void> deleteUser(@PathVariable String maSinhVien) {
        userService.deleteUser(maSinhVien);
        return ResponseEntity.noContent().build();
    }
}
