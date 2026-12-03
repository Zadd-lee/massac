package com.mink.massac.global.security.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import java.util.Collection;
import javax.crypto.SecretKey;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

/** 토큰 발급·검증 담당. 토큰 문자열과 Authentication 사이의 변환을 여기에 모은다. */
@Component
public class JwtProvider {

    /** 권한 목록을 담을 claim 이름. */
    public static final String AUTHORITIES_CLAIM = "auth";

    private final JwtProperties properties;
    private final SecretKey key;

    public JwtProvider(JwtProperties properties) {
        this.properties = properties;
        this.key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(properties.secret()));
    }

    /**
     * 액세스 토큰 발급.
     *
     * @param userId      subject에 넣을 사용자 id
     * @param authorities permission 코드 목록 (예: "class:update")
     */
    public String createAccessToken(Long userId, Collection<String> authorities) {
        // TODO(직접 구현): Jwts.builder()로 subject=userId, AUTHORITIES_CLAIM=authorities,
        //  issuedAt, expiration(now + properties.accessTokenValidity())를 넣고 key로 서명한다.
        throw new UnsupportedOperationException("TODO: createAccessToken");
    }

    /** 리프레시 토큰 발급. 권한은 넣지 않는다 (재발급 시 DB에서 다시 읽는다). */
    public String createRefreshToken(Long userId) {
        // TODO(직접 구현): subject=userId, expiration(now + properties.refreshTokenValidity())
        throw new UnsupportedOperationException("TODO: createRefreshToken");
    }

    /**
     * 서명과 만료를 검증하고 claims를 꺼낸다.
     * 만료면 AuthErrorCode.EXPIRED_TOKEN, 그 밖의 오류면 AuthErrorCode.INVALID_TOKEN으로 CustomException을 던진다.
     */
    public Claims parseClaims(String token) {
        // TODO(직접 구현): Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload()
        //  ExpiredJwtException → EXPIRED_TOKEN, JwtException·IllegalArgumentException → INVALID_TOKEN
        throw new UnsupportedOperationException("TODO: parseClaims");
    }

    /** 검증된 토큰으로 Authentication을 만든다. principal은 AuthUser, authorities는 AUTHORITIES_CLAIM. */
    public Authentication getAuthentication(String token) {
        // TODO(직접 구현): parseClaims → AuthUser(userId) + SimpleGrantedAuthority 목록
        //  → UsernamePasswordAuthenticationToken.authenticated(principal, null, authorities)
        throw new UnsupportedOperationException("TODO: getAuthentication");
    }

    /** 토큰의 남은 유효 시간(ms). 로그아웃 시 블랙리스트 TTL로 쓴다. */
    public long getRemainingMillis(String token) {
        // TODO(직접 구현): parseClaims(token).getExpiration() - 현재 시각
        throw new UnsupportedOperationException("TODO: getRemainingMillis");
    }
}
