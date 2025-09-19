package com.dinkycodes.DTO;

import lombok.Data;

import java.util.Date;

@Data
public class TokenResponse {
    private Boolean isValid;
    private String userName;
    private String role;
    private Date expiresAt;
}
