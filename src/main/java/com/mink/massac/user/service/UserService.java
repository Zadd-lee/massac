package com.mink.massac.user.service;

import com.mink.massac.global.exception.CustomException;
import com.mink.massac.user.User;
import com.mink.massac.user.dto.UserCreateRequest;
import com.mink.massac.user.dto.UserResponse;
import com.mink.massac.user.exception.UserErrorCode;
import com.mink.massac.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public UserResponse create(UserCreateRequest request) {
        validateEmailNotUsed(request.email());
        User user = User.create(request.name(), request.phone(), request.email());
        return UserResponse.from(userRepository.save(user));
    }

    private void validateEmailNotUsed(String email) {
        if (userRepository.existsByEmail(email)) {
            throw new CustomException(UserErrorCode.DUPLICATE_EMAIL);
        }
    }
}
