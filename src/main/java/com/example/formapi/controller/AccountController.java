package com.example.formapi.controller;

import com.example.formapi.dto.request.LoginRequest;
import com.example.formapi.dto.request.RegisterRequest;
import com.example.formapi.dto.response.BaseResponse;
import com.example.formapi.entity.Account;
import com.example.formapi.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping("/register")
    public ResponseEntity<BaseResponse> create(@Valid @RequestBody RegisterRequest request) {
        return accountService.create(request);
    }

    @PostMapping("/login")
    public ResponseEntity<BaseResponse> login(@Valid @RequestBody LoginRequest request) {
        return accountService.login(request);
    }

    @GetMapping
    public ResponseEntity<?> getAccount(@Valid UUID id) {
        Account account = accountService.getAccount(id);
        return ResponseEntity.status(200).body(account);
    }
}
