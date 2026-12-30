package com.mink.massac.global.exception;

import org.springframework.http.HttpStatus;

/** 도메인별 ErrorCode enum이 구현하는 공통 인터페이스. */
public interface ErrorCode {

    HttpStatus getStatus();

    String getCode();

    String getMessage();
}
