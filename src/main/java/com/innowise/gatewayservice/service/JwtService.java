package com.innowise.gatewayservice.service;

import io.jsonwebtoken.Claims;

public interface JwtService {

    Claims validateToken(String token);
    String getUserIdFromToken(String token);
    String getUserRoleFromToken(String token);
    boolean isValidToken(String token);
}
