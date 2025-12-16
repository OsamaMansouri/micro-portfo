package com.portfolio.auth_service.service;

import com.portfolio.auth_service.dto.*;
import com.portfolio.auth_service.entity.Admin;
import com.portfolio.auth_service.repository.AdminRepository;
import com.portfolio.auth_service.security.JwtTokenProvider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class AuthService {
    
    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final TokenBlacklistService tokenBlacklistService;
    
    public AuthService(AdminRepository adminRepository, 
                      PasswordEncoder passwordEncoder,
                      JwtTokenProvider jwtTokenProvider,
                      TokenBlacklistService tokenBlacklistService) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
        this.tokenBlacklistService = tokenBlacklistService;
    }
    
    public LoginResponse login(LoginRequest request) {
        Admin admin = adminRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));
        
        if (!passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }
        
        String accessToken = jwtTokenProvider.generateAccessToken(admin.getUsername(), admin.getId());
        String refreshToken = jwtTokenProvider.generateRefreshToken(admin.getUsername());
        
        Long accessTokenExpiresIn = jwtTokenProvider.getAccessTokenExpiration() / 1000;
        Long refreshTokenExpiresIn = jwtTokenProvider.getRefreshTokenExpiration() / 1000;
        
        return new LoginResponse(accessToken, refreshToken, "Bearer", accessTokenExpiresIn, refreshTokenExpiresIn);
    }
    
    public LoginResponse refreshToken(RefreshTokenRequest request) {
        if (!jwtTokenProvider.validateToken(request.getRefreshToken())) {
            throw new RuntimeException("Invalid refresh token");
        }
        
        if (tokenBlacklistService.isTokenBlacklisted(request.getRefreshToken())) {
            throw new RuntimeException("Refresh token has been revoked");
        }
        
        String username = jwtTokenProvider.extractUsername(request.getRefreshToken());
        Admin admin = adminRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        String accessToken = jwtTokenProvider.generateAccessToken(admin.getUsername(), admin.getId());
        String refreshToken = jwtTokenProvider.generateRefreshToken(admin.getUsername());
        
        Long accessTokenExpiresIn = jwtTokenProvider.getAccessTokenExpiration() / 1000;
        Long refreshTokenExpiresIn = jwtTokenProvider.getRefreshTokenExpiration() / 1000;
        
        return new LoginResponse(accessToken, refreshToken, "Bearer", accessTokenExpiresIn, refreshTokenExpiresIn);
    }
    
    public void logout(String token) {
        Date expiration = jwtTokenProvider.extractExpiration(token);
        tokenBlacklistService.blacklistToken(token, expiration.getTime());
    }
    
    public UserResponse getCurrentUser(String username) {
        Admin admin = adminRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return new UserResponse(admin.getId(), admin.getUsername(), admin.getEmail());
    }
    
    public void resetAdminPassword() {
        Admin admin = adminRepository.findByUsername("admin")
                .orElseGet(() -> {
                    Admin newAdmin = new Admin();
                    newAdmin.setUsername("admin");
                    newAdmin.setEmail("admin@example.com");
                    return newAdmin;
                });
        
        admin.setPassword(passwordEncoder.encode("admin123"));
        adminRepository.save(admin);
    }
}