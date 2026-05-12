package com.example.identity_service.service;

import com.example.identity_service.dto.request.AuthenticationRequest;
import com.example.identity_service.exception.CustomException;
import com.example.identity_service.exception.ErrorCode;
import com.example.identity_service.repository.UserRepo;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private UserRepo userRepo;

    public AuthenticationService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public boolean authenticate(AuthenticationRequest request){
        var user = userRepo.findByUsername(request.getUsername())
                .orElseThrow(()-> new CustomException(ErrorCode.USER_NOT_EXISTED));
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);
        return passwordEncoder.matches(request.getPassword(), user.getPassword());
    }
}
