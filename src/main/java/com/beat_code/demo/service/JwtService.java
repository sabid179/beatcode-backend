package com.beat_code.demo.service;

import java.util.Date;

public interface JwtService {

    String generateToken(Long userId);

    Long extractUserId(String token);

    boolean validateToken(String token, Long userId);
}