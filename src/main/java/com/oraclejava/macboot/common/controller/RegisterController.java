package com.oraclejava.macboot.common.controller;

import com.oraclejava.macboot.admin.form.RegisterForm;
import com.oraclejava.macboot.common.controller.AbstractController;
import com.oraclejava.macboot.common.service.auth.api.RegisterService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegisterController extends AbstractController {
    private final RegisterService registerService;

    @Autowired
    public RegisterController(RegisterService registerService) {
        this.registerService = registerService;
    }

    @PostMapping("/register")
    public String register(@Valid RegisterForm registerForm,
                           BindingResult bindingResult,
                           Model model) {
        if (registerForm.getPassword() != null
                && !registerForm.getPassword().equals(registerForm.getPasswordConfirm())) {
            bindingResult.rejectValue("passwordConfirm", "password.mismatch", "비밀번호가 일치하지 않습니다.");
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("form", "register");
            model.addAttribute("registerError", bindingResult.getAllErrors().get(0).getDefaultMessage());
            return "login";
        }
        try {
            registerService.register(registerForm);
        } catch (IllegalArgumentException e) {
            model.addAttribute("form", "register");
            model.addAttribute("registerError", e.getMessage());
            return "login";
        }
        return redirect("/login?registered");
    }
}
