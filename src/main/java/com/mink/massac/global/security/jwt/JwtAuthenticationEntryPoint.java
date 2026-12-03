package com.mink.massac.global.security.jwt;

import com.mink.massac.auth.exception.AuthErrorCode;
import com.mink.massac.global.exception.ErrorCode;
import com.mink.massac.global.exception.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

/** 인증 없이 보호된 경로에 접근하면 401 + ErrorResponse를 응답한다. */
@Component
@RequiredArgsConstructor
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final JsonMapper jsonMapper;

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException authException) throws IOException {
        // 필터가 남긴 실패 원인(만료, 위조, 로그아웃 등)이 있으면 그 코드로 응답한다.
        Object cause = request.getAttribute(JwtAuthenticationFilter.EXCEPTION_ATTRIBUTE);
        ErrorCode errorCode = cause instanceof ErrorCode code ? code : AuthErrorCode.UNAUTHORIZED;

        response.setStatus(errorCode.getStatus().value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        jsonMapper.writeValue(response.getWriter(), ErrorResponse.of(errorCode));
    }
}
