package com.mink.massac.global.security.jwt;

/**
 * 인증된 사용자. SecurityContext의 principal로 들어가고,
 * 컨트롤러에서는 {@code @AuthenticationPrincipal AuthUser authUser}로 받는다.
 * 권한(permission)은 Authentication의 authorities에 따로 담는다.
 */
public record AuthUser(Long userId) {
}
