package com.mink.massac.auth.repository;

import java.time.Duration;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

/**
 * Redis에 리프레시 토큰과 로그아웃된 액세스 토큰(블랙리스트)을 저장한다.
 * 키 형식: refresh:{userId} → 리프레시 토큰, blacklist:{accessToken} → "logout"
 */
@Repository
@RequiredArgsConstructor
public class RefreshTokenRepository {

    private static final String REFRESH_PREFIX = "refresh:";
    private static final String BLACKLIST_PREFIX = "blacklist:";

    private final StringRedisTemplate redisTemplate;

    /** 사용자당 리프레시 토큰 1개. 다시 로그인하면 덮어쓴다. */
    public void save(Long userId, String refreshToken, Duration ttl) {
        // TODO(직접 구현): redisTemplate.opsForValue().set(키, 값, ttl)
        throw new UnsupportedOperationException("TODO: save");
    }

    public Optional<String> findByUserId(Long userId) {
        // TODO(직접 구현)
        throw new UnsupportedOperationException("TODO: findByUserId");
    }

    public void deleteByUserId(Long userId) {
        // TODO(직접 구현)
        throw new UnsupportedOperationException("TODO: deleteByUserId");
    }

    /** 로그아웃한 액세스 토큰을 남은 유효 시간 동안만 막는다. */
    public void addBlacklist(String accessToken, Duration ttl) {
        // TODO(직접 구현)
        throw new UnsupportedOperationException("TODO: addBlacklist");
    }

    public boolean isBlacklisted(String accessToken) {
        // TODO(직접 구현): redisTemplate.hasKey(...)
        throw new UnsupportedOperationException("TODO: isBlacklisted");
    }
}
