package com.taalpe.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.taalpe.dto.UserCreateDto;
import com.taalpe.dto.UserResponseDto;
import com.taalpe.dto.UserUpdateDto;
import com.taalpe.model.User;
import com.taalpe.repository.UserRepository;

@Service
@Transactional
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserResponseDto createUser(UserCreateDto userCreateDto) {
        // Check if username or email already exists
        if (userRepository.existsByUsername(userCreateDto.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        if (userRepository.existsByEmail(userCreateDto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setUsername(userCreateDto.getUsername());
        user.setEmail(userCreateDto.getEmail());
        user.setPassword(passwordEncoder.encode(userCreateDto.getPassword()));
        user.setDisplayName(userCreateDto.getDisplayName());
        user.setBio(userCreateDto.getBio());
        user.setFollowersCount(0);
        user.setFollowingCount(0);
        user.setVideosCount(0);
        user.setLikesCount(0);

        User savedUser = userRepository.save(user);
        return convertToResponseDto(savedUser);
    }

    @Transactional(readOnly = true)
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Optional<UserResponseDto> getUserById(Long id) {
        return userRepository.findById(id)
                .map(this::convertToResponseDto);
    }

    @Transactional(readOnly = true)
    public Optional<UserResponseDto> getUserByUsername(String username) {
        Optional<User> user = userRepository.findByUsername(username);
        return user.map(this::convertToResponseDto);
    }

    @Transactional(readOnly = true)
    public List<UserResponseDto> searchUsers(String searchTerm) {
        return userRepository.searchByDisplayNameOrUsername(searchTerm).stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }

    public UserResponseDto updateUser(Long id, UserUpdateDto userUpdateDto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Check if new username already exists (if provided and different)
        if (userUpdateDto.getUsername() != null && 
            !userUpdateDto.getUsername().equals(user.getUsername()) &&
            userRepository.existsByUsername(userUpdateDto.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (userUpdateDto.getUsername() != null) {
            user.setUsername(userUpdateDto.getUsername());
        }
        if (userUpdateDto.getDisplayName() != null) {
            user.setDisplayName(userUpdateDto.getDisplayName());
        }
        if (userUpdateDto.getBio() != null) {
            user.setBio(userUpdateDto.getBio());
        }
        if (userUpdateDto.getProfilePictureUrl() != null) {
            user.setProfilePictureUrl(userUpdateDto.getProfilePictureUrl());
        }

        user.setUpdatedAt(LocalDateTime.now());
        User updatedUser = userRepository.save(user);
        return convertToResponseDto(updatedUser);
    }

    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        userRepository.delete(user);
    }

    @Transactional(readOnly = true)
    public List<UserResponseDto> getTopUsersByFollowers() {
        return userRepository.findTopUsersByFollowers().stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }

    private UserResponseDto convertToResponseDto(User user) {
        UserResponseDto dto = new UserResponseDto();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setDisplayName(user.getDisplayName());
        dto.setBio(user.getBio());
        dto.setProfilePictureUrl(user.getProfilePictureUrl());
        dto.setFollowersCount(user.getFollowersCount());
        dto.setFollowingCount(user.getFollowingCount());
        dto.setVideosCount(user.getVideosCount());
        dto.setLikesCount(user.getLikesCount());
        dto.setCreatedAt(user.getCreatedAt());
        dto.setUpdatedAt(user.getUpdatedAt());
        return dto;
    }
}
