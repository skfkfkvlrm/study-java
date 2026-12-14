package com.oraclejava.macboot.front.controller.vaildation;

import com.oraclejava.macboot.admin.form.RegisterForm;
import com.oraclejava.macboot.persistence.repository.auth.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class RegisterValidator {
    private final UserRepository userRepository;
    @Autowired
    public RegisterValidator(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public boolean isEmailDup(RegisterForm registerForm) {
        return userRepository.findByEmail(registerForm.getEmail()) != null;
    }

    public boolean isDifferPassword(RegisterForm registerForm) {
        return !registerForm.getPassword().equals(registerForm.getPasswordConfirm());
    }
}
