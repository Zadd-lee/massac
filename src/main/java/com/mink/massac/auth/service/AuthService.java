package com.mink.massac.auth.service;

import com.mink.massac.auth.dto.LoginRequest;
import com.mink.massac.auth.dto.TokenResponse;
import com.mink.massac.auth.repository.RefreshTokenRepository;
import com.mink.massac.global.security.jwt.JwtProperties;
import com.mink.massac.global.security.jwt.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final JwtProvider jwtProvider;
    private final JwtProperties jwtProperties;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    // TODO(직접 구현): users·basic_auth 엔티티와 Flyway 스크립트를 만든 뒤 Repository를 주입한다.

    /** 로그인: 아이디·비밀번호 확인 → 토큰 2개 발급 → 리프레시 토큰 Redis 저장. */
    public TokenResponse login(LoginRequest request) {
        // TODO(직접 구현)
        //  1. loginId로 basic_auth 조회, 없거나 passwordEncoder.matches 실패 → AuthErrorCode.LOGIN_FAILED
        //     (아이디가 없는지, 비밀번호가 틀렸는지 구분해서 알려주지 않는다)
        //  2. 사용자 status가 활성인지 확인 (Status.DELETED 등은 거절)
        //  3. user_role → role_permission으로 permission 코드 목록 조회
        //  4. createAccessToken / createRefreshToken
        //  5. refreshTokenRepository.save(userId, refreshToken, jwtProperties.refreshTokenValidity())
        throw new UnsupportedOperationException("TODO: login");
    }

    /** 재발급: 리프레시 토큰 검증 → Redis 값과 비교 → 토큰 2개 새로 발급(Rotation). */
    public TokenResponse reissue(String refreshToken) {
        // TODO(직접 구현)
        //  1. jwtProvider.parseClaims(refreshToken)으로 userId 꺼내기
        //  2. Redis에 저장된 값과 다르면 INVALID_REFRESH_TOKEN (탈취 의심 시 Redis 값도 삭제할지 결정)
        //  3. permission을 DB에서 다시 읽어 새 액세스 토큰 발급 (권한 변경 즉시 반영)
        //  4. 새 리프레시 토큰을 저장해 이전 것을 무효화
        throw new UnsupportedOperationException("TODO: reissue");
    }

    /** 로그아웃: 리프레시 토큰 삭제 + 액세스 토큰을 남은 시간만큼 블랙리스트 등록. */
    public void logout(Long userId, String accessToken) {
        // TODO(직접 구현)
        //  refreshTokenRepository.deleteByUserId(userId)
        //  refreshTokenRepository.addBlacklist(accessToken, Duration.ofMillis(jwtProvider.getRemainingMillis(accessToken)))
        throw new UnsupportedOperationException("TODO: logout");
    }
}
