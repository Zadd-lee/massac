package com.mink.massac.global.security.jwt;

import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * application.properties의 jwt.* 값.
 *
 * @param secret               HMAC 서명 키 (Base64, 디코딩 후 32바이트 이상). 환경변수 JWT_SECRET으로만 주입한다.
 * @param accessTokenValidity  액세스 토큰 유효 시간
 * @param refreshTokenValidity 리프레시 토큰 유효 시간 (Redis TTL에도 사용)
 */
@ConfigurationProperties(prefix = "jwt")
public record JwtProperties(String secret, Duration accessTokenValidity, Duration refreshTokenValidity) {
}
