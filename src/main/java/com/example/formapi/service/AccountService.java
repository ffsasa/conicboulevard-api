package com.example.formapi.service;

import com.example.formapi.dto.request.LoginRequest;
import com.example.formapi.dto.request.RegisterRequest;
import com.example.formapi.dto.response.BaseResponse;
import com.example.formapi.entity.Account;
import org.springframework.http.ResponseEntity;

import java.util.UUID;

public interface AccountService {
    ResponseEntity<BaseResponse> create(RegisterRequest request);
    ResponseEntity<BaseResponse> login(LoginRequest request);
    Account getAccount(UUID id);
}
