package com.mink.massac.user.entity;

import com.mink.massac.global.constant.Status;
import com.mink.massac.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class User extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String phone;
    @Column(nullable = false, unique = true)
    private String email;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Status status;

    /** 새 사용자. id는 DB가 정하고, 상태는 항상 USE로 시작한다. */
    public static User create(String name, String phone, String email) {
        return new User(null, name, phone, email, Status.USE);
    }

    public void update(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    /** 소프트 삭제. 행은 남기고 상태만 바꾼다. */
    public void delete() {
        this.status = Status.DELETED;
    }
}
