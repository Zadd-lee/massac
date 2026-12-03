package com.mink.massac.auth.controller;

import com.mink.massac.auth.dto.LoginRequest;
import com.mink.massac.auth.dto.ReissueRequest;
import com.mink.massac.auth.dto.TokenResponse;
import com.mink.massac.auth.service.AuthService;
import com.mink.massac.global.security.jwt.AuthUser;
import com.mink.massac.global.security.jwt.JwtAuthenticationFilter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/reissue")
    public ResponseEntity<TokenResponse> reissue(@Valid @RequestBody ReissueRequest request) {
        return ResponseEntity.ok(authService.reissue(request.refreshToken()));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@AuthenticationPrincipal AuthUser authUser,
                                       @RequestHeader(JwtAuthenticationFilter.AUTHORIZATION_HEADER) String authorization) {
        String accessToken = authorization.substring(JwtAuthenticationFilter.BEARER_PREFIX.length());
        authService.logout(authUser.userId(), accessToken);
        return ResponseEntity.noContent().build();
    }
}
