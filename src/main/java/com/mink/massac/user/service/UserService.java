package com.mink.massac.user.service;

import com.mink.massac.global.constant.Status;
import com.mink.massac.global.exception.CustomException;
import com.mink.massac.user.entity.User;
import com.mink.massac.user.dto.UserCreateRequest;
import com.mink.massac.user.dto.UserResponse;
import com.mink.massac.user.dto.UserUpdateRequest;
import com.mink.massac.user.exception.UserErrorCode;
import com.mink.massac.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

    public UserResponse get(Long id) {
        return UserResponse.from(findUser(id));
    }

    public Page<UserResponse> getAll(Pageable pageable) {
        return userRepository.findAllByStatusNot(Status.DELETED, pageable).map(UserResponse::from);
    }

    @Transactional
    public UserResponse update(Long id, UserUpdateRequest request) {
        User user = findUser(id);
        // 대소문자만 바꾸는 수정은 본인 이메일이므로 중복으로 보지 않는다 (MySQL은 대소문자를 구분하지 않는다)
        if (!user.getEmail().equalsIgnoreCase(request.email())) {
            validateEmailNotUsed(request.email());
        }
        user.update(request.name(), request.phone(), request.email());
        return UserResponse.from(user);
    }

    @Transactional
    public void delete(Long id) {
        findUser(id).delete();
    }

    /** 삭제된 사용자는 없는 사용자로 본다. */
    private User findUser(Long id) {
        return userRepository.findByIdAndStatusNot(id, Status.DELETED)
                .orElseThrow(() -> new CustomException(UserErrorCode.USER_NOT_FOUND));
    }

    /** 삭제된 사용자의 이메일도 다시 쓸 수 없다 (users.email 유니크 제약과 같은 기준). */
    private void validateEmailNotUsed(String email) {
        if (userRepository.existsByEmail(email)) {
            throw new CustomException(UserErrorCode.DUPLICATE_EMAIL);
        }
    }
}
