package com.acme.service;

import com.acme.dto.LoginRequest;
import com.acme.dto.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final RestClient restClient;

    public LoginResponse login(LoginRequest req) {
        return restClient.post()
                .uri("auth/login")
                .body(req)
                .retrieve()
                .body(LoginResponse.class);
    }
}
