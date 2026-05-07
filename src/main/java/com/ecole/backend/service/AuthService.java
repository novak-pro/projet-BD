package com.ecole.backend.service;

import com.ecole.backend.dto.request.LoginRequest;
import com.ecole.backend.dto.response.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest request);
}
