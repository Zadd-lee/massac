package com.mink.massac.user;

import com.mink.massac.global.constant.Status;
import com.mink.massac.support.TestcontainersConfiguration;
import com.mink.massac.user.entity.User;
import com.mink.massac.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.anonymous;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** 로그인을 만들기 전이라 가짜 로그인 사용자(@WithMockUser)로 호출한다. */
@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
@WithMockUser(username = "operator")
class UserApiTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @BeforeEach
    void clear() {
        userRepository.deleteAll();
    }

    @Test
    @DisplayName("등록하면 201이고, 상태는 USE이며, 등록자가 기록된다")
    void create() throws Exception {
        mockMvc.perform(json(post("/api/users"), "홍길동", "010-0000-0000", "hong@example.com"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name").value("홍길동"))
                .andExpect(jsonPath("$.status").value("USE"));

        assertThat(jdbcTemplate.queryForObject("select created_by from users where created_at is not null", String.class))
                .isEqualTo("operator");
    }

    @Test
    @DisplayName("필수값이 비었거나 이메일 형식이 아니면 400")
    void createInvalid() throws Exception {
        mockMvc.perform(json(post("/api/users"), "", "010-0000-0000", "hong@example.com"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("C001"));
        mockMvc.perform(json(post("/api/users"), "홍길동", "010-0000-0000", "not-email"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("이미 있는 이메일로 등록하면 409. 삭제된 사용자의 이메일도 마찬가지다")
    void createDuplicateEmail() throws Exception {
        User user = save("홍길동", "hong@example.com");
        mockMvc.perform(json(post("/api/users"), "김철수", "010-1111-1111", "hong@example.com"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("U002"));

        mockMvc.perform(delete("/api/users/{id}", user.getId()).with(csrf())).andExpect(status().isNoContent());
        mockMvc.perform(json(post("/api/users"), "김철수", "010-1111-1111", "hong@example.com"))
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("한 명을 조회한다. 없으면 404")
    void getOne() throws Exception {
        User user = save("홍길동", "hong@example.com");
        mockMvc.perform(get("/api/users/{id}", user.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("hong@example.com"));
        mockMvc.perform(get("/api/users/{id}", user.getId() + 1))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("U001"));
    }

    @Test
    @DisplayName("수정하면 값이 바뀐다. 이메일을 그대로 두어도 되고, 남의 이메일이면 409")
    void update() throws Exception {
        User user = save("홍길동", "hong@example.com");
        save("김철수", "kim@example.com");

        mockMvc.perform(json(put("/api/users/{id}", user.getId()), "홍길순", "010-2222-2222", "hong@example.com"))
                .andExpect(status().isOk());
        User updated = userRepository.findById(user.getId()).orElseThrow();
        assertThat(updated.getName()).isEqualTo("홍길순");
        assertThat(updated.getPhone()).isEqualTo("010-2222-2222");

        mockMvc.perform(json(put("/api/users/{id}", user.getId()), "홍길순", "010-2222-2222", "kim@example.com"))
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("삭제하면 행은 DELETED로 남고, 조회와 목록에서는 사라진다")
    void softDelete() throws Exception {
        User deleted = save("홍길동", "hong@example.com");
        save("김철수", "kim@example.com");

        mockMvc.perform(delete("/api/users/{id}", deleted.getId()).with(csrf())).andExpect(status().isNoContent());

        assertThat(userRepository.findById(deleted.getId()).orElseThrow().getStatus()).isEqualTo(Status.DELETED);
        mockMvc.perform(get("/api/users/{id}", deleted.getId())).andExpect(status().isNotFound());
        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(1))
                .andExpect(jsonPath("$.content[0].name").value("김철수"));
        mockMvc.perform(delete("/api/users/{id}", deleted.getId()).with(csrf())).andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("로그인하지 않으면 401")
    void withoutLogin() throws Exception {
        mockMvc.perform(get("/api/users").with(anonymous())).andExpect(status().isUnauthorized());
    }

    private User save(String name, String email) {
        return userRepository.save(User.create(name, "010-0000-0000", email));
    }

    private MockHttpServletRequestBuilder json(MockHttpServletRequestBuilder builder, String name, String phone, String email) {
        return builder.with(csrf()).contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"name": "%s", "phone": "%s", "email": "%s"}
                        """.formatted(name, phone, email));
    }
}
