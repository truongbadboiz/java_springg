package com.example.demo.service.impl;

import com.example.demo.dto.request.UserCreationRequest;
import com.example.demo.dto.request.UserUpdateRequest;
import com.example.demo.dto.response.UserResponse;
import com.example.demo.entity.User;
import com.example.demo.exception.AppException;
import com.example.demo.exception.ErrorCode;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
  @Autowired
    private final UserRepository userRepository;
@Autowired
    private final UserMapper userMapper;
    @Override
    @Transactional
    public User createUser(UserCreationRequest request) {

        if(userRepository.existsByMaSinhVien(request.getMaSinhVien())) {
            throw new AppException(ErrorCode.USER_EXISTED);
        }

        if(userRepository.existsByEmail(request.getEmail())) {
            throw new AppException(ErrorCode.USER_EXISTED);
        }
       User sinh_vien = userMapper.toUser(request);
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);
        sinh_vien.setPassword(passwordEncoder.encode(request.getPassword()));
        sinh_vien.setNgayTao(LocalDateTime.now());
        sinh_vien.setNgayCapNhat(LocalDateTime.now());
        return userRepository.save(sinh_vien);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public UserResponse getUserById(String id) {
        return userMapper.toUserResponse(userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id)));
    }

    @Override
    @Transactional
    public UserResponse updateUser(String maSinhVien, UserUpdateRequest request) {
        User existingUser = userRepository.findById(maSinhVien)
                .orElseThrow(() -> new RuntimeException("User not found with id: "));
        userMapper.updateUser(existingUser,request);
        existingUser.setNgayCapNhat(LocalDateTime.now());
        return userMapper.toUserResponse(userRepository.save(existingUser));
    }


    @Override
    @Transactional
    public void deleteUser(String maSinhVien) {
        if (!userRepository.existsById(maSinhVien)) {
            throw new EntityNotFoundException("Không tìm thấy sinh viên với mã: " + maSinhVien);
        }
        try {
            userRepository.deleteById(maSinhVien);
        } catch (org.springframework.dao.DataIntegrityViolationException e) {
            throw new RuntimeException("Không thể xoá sinh viên vì còn dữ liệu liên quan.");
        }
    }

}
