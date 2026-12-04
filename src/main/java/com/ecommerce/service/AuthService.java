package com.ecommerce.service;

import com.ecommerce.dto.AuthResponse;
import com.ecommerce.dto.LoginRequest;

public interface AuthService {
	AuthResponse login(LoginRequest request);
}
