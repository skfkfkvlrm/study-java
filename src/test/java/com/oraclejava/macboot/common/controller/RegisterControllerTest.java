package com.oraclejava.macboot.common.controller;

import com.oraclejava.macboot.persistence.entity.auth.RoleType;
import com.oraclejava.macboot.persistence.entity.auth.User;
import com.oraclejava.macboot.persistence.repository.auth.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@Transactional
@Rollback
class RegisterControllerTest {

    private static final String TEST_EMAIL = "test_register_rollback@example.com";

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @PersistenceContext
    private EntityManager entityManager;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext)
                .apply(springSecurity())
                .build();
    }

    @Test
    void anonymousUserCanRegisterAndSaveToDatabase() throws Exception {
        mockMvc.perform(post("/register")
                        .param("username", "테스터")
                        .param("email", TEST_EMAIL)
                        .param("password", "Test1234!")
                        .param("passwordConfirm", "Test1234!"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?registered"));

        entityManager.flush();
        entityManager.clear();

        User saved = userRepository.findByEmail(TEST_EMAIL);
        assertNotNull(saved);
        assertTrue(saved.isActive());
        assertTrue(passwordEncoder.matches("Test1234!", saved.getPassword()));
        assertTrue(saved.getRoles().stream().anyMatch(r -> r.getRole() == RoleType.ROLE_USER));
    }

    @Test
    void registerFailsWhenPasswordMismatch() throws Exception {
        mockMvc.perform(post("/register")
                        .param("username", "테스터")
                        .param("email", TEST_EMAIL)
                        .param("password", "Test1234!")
                        .param("passwordConfirm", "Mismatch123!"))
                .andExpect(status().isOk())
                .andExpect(view().name("login"))
                .andExpect(model().attribute("form", "register"))
                .andExpect(model().attribute("registerError", "비밀번호가 일치하지 않습니다."));

        assertNull(userRepository.findByEmail(TEST_EMAIL));
    }

    @Test
    void registerFailsWhenEmailAlreadyExists() throws Exception {
        mockMvc.perform(post("/register")
                        .param("username", "테스터")
                        .param("email", TEST_EMAIL)
                        .param("password", "Test1234!")
                        .param("passwordConfirm", "Test1234!"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?registered"));

        entityManager.flush();
        entityManager.clear();

        mockMvc.perform(post("/register")
                        .param("username", "테스터2")
                        .param("email", TEST_EMAIL)
                        .param("password", "Test1234!")
                        .param("passwordConfirm", "Test1234!"))
                .andExpect(status().isOk())
                .andExpect(view().name("login"))
                .andExpect(model().attribute("form", "register"))
                .andExpect(model().attribute("registerError", "이미 사용 중인 이메일입니다."));
    }
}
