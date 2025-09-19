package com.dinkycodes.service;

import com.dinkycodes.DTO.TokenGenerationRequest;
import com.dinkycodes.DTO.TokenRequest;
import com.dinkycodes.DTO.TokenResponse;
import com.dinkycodes.components.JwtUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final JwtUtil jwtUtil;

    public AuthService(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    public TokenResponse validateToken(TokenRequest request){
        String token = request.getToken();
        TokenResponse response = new TokenResponse();
        if(jwtUtil.validateToken(request.getToken())){
            response.setUserName(jwtUtil.extractUsername(token));
            response.setRole(jwtUtil.extractRole(token));
            response.setIsValid(Boolean.TRUE);
            response.setExpiresAt(jwtUtil.extractExpiration(token));
        }
        else {
            response.setIsValid(Boolean.FALSE);
        }
        return response;
    }

    public String generateToken(TokenGenerationRequest tokenGenerationRequest) {
        return jwtUtil.generateToken(tokenGenerationRequest);
    }
}
