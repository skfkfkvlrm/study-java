package com.oraclejava.macboot.common.service.auth;

import com.oraclejava.macboot.admin.form.RegisterForm;
import com.oraclejava.macboot.common.service.auth.api.RegisterService;
import com.oraclejava.macboot.persistence.entity.auth.Role;
import com.oraclejava.macboot.persistence.entity.auth.RoleType;
import com.oraclejava.macboot.persistence.entity.auth.User;
import com.oraclejava.macboot.persistence.repository.auth.RoleRepository;
import com.oraclejava.macboot.persistence.repository.auth.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
public class RegisterServiceImpl implements RegisterService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public RegisterServiceImpl(UserRepository userRepository,
                               RoleRepository roleRepository,
                               BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void register(RegisterForm registerForm) {
        if (userRepository.existsByEmail(registerForm.getEmail())) {
            throw new IllegalArgumentException("이미 사용 중인 이메일입니다.");
        }
        User user = new User();
        user.setFirstName(registerForm.getUsername());
        user.setEmail(registerForm.getEmail());
        user.setPassword(passwordEncoder.encode(registerForm.getPassword()));
        user.setActive(true);
        Role role = roleRepository.findByRole(RoleType.ROLE_USER)
                .orElseThrow(() -> new IllegalStateException("기본 권한(ROLE_USER)이 존재하지 않습니다."));
        user.setRoles(Set.of(role));
        userRepository.save(user);
    }
}
