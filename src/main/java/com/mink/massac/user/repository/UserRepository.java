package com.mink.massac.user.repository;

import com.mink.massac.global.constant.Status;
import com.mink.massac.user.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByIdAndStatusNot(Long id, Status status);

    Page<User> findAllByStatusNot(Status status, Pageable pageable);

    boolean existsByEmail(String email);
}
