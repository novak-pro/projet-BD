package com.ecole.backend.service.impl;

import com.ecole.backend.dto.request.LoginRequest;
import com.ecole.backend.dto.response.LoginResponse;
import com.ecole.backend.entity.Admin;
import com.ecole.backend.repository.AdminRepository;
import com.ecole.backend.security.JwtUtil;
import com.ecole.backend.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AdminRepository adminRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @Override
    public LoginResponse login(LoginRequest request) {
        Admin admin = adminRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Identifiants incorrects"));

        if (!passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
            throw new RuntimeException("Identifiants incorrects");
        }

        String role = switch (admin.getTypeAdmin()) {
            case 0 -> "ROLE_ROOT";
            case 1 -> "ROLE_ADMIN";
            case 2 -> "ROLE_FONDATEUR";
            case 3 -> "ROLE_DIRECTEUR";
            default -> "ROLE_ADMIN";
        };

        String token = jwtUtil.generateToken(admin.getUsername(), role);
        return new LoginResponse(token, admin.getUsername(), role, admin.getNom());
    }
}
