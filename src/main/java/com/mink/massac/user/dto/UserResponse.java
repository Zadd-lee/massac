package com.mink.massac.user.dto;

import com.mink.massac.global.constant.Status;
import com.mink.massac.user.entity.User;

public record UserResponse(Long id, String name, String phone, String email, Status status) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getPhone(), user.getEmail(), user.getStatus());
    }
}
