package com.mink.massac.global.security.jwt;

import com.mink.massac.auth.repository.RefreshTokenRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Authorization: Bearer {토큰} 헤더를 읽어 SecurityContext에 인증 정보를 넣는다.
 * SecurityConfig에서 직접 생성해 등록한다 (@Component로 만들면 서블릿 필터로 한 번 더 등록된다).
 */
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    public static final String AUTHORIZATION_HEADER = "Authorization";
    public static final String BEARER_PREFIX = "Bearer ";

    /** 실패 원인을 EntryPoint에 넘기는 request attribute 이름. 값은 AuthErrorCode. */
    public static final String EXCEPTION_ATTRIBUTE = "authException";

    private final JwtProvider jwtProvider;
    private final RefreshTokenRepository refreshTokenRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        // TODO(직접 구현)
        //  1. resolveToken(request)로 토큰을 꺼낸다. 없으면 그냥 다음 필터로 (permitAll 경로일 수 있음).
        //  2. refreshTokenRepository.isBlacklisted(token)이면 EXCEPTION_ATTRIBUTE = LOGGED_OUT_TOKEN 저장 후 다음 필터로.
        //  3. jwtProvider.getAuthentication(token)을 SecurityContextHolder에 넣는다.
        //  4. CustomException이 나면 SecurityContext를 비우고 EXCEPTION_ATTRIBUTE에 errorCode를 저장한다.
        //     여기서 응답을 직접 쓰지 않는다. 인증이 필요한 경로면 EntryPoint가 401을 응답한다.
        chain.doFilter(request, response);
    }

    private String resolveToken(HttpServletRequest request) {
        // TODO(직접 구현): AUTHORIZATION_HEADER가 BEARER_PREFIX로 시작하면 뒤쪽 문자열, 아니면 null
        return null;
    }
}
