package com.oraclejava.macboot.common.controller;

import com.oraclejava.macboot.admin.form.RegisterForm;
import com.oraclejava.macboot.common.service.auth.api.RegisterService;
import com.oraclejava.macboot.front.controller.vaildation.RegisterValidator;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class RegisterController extends AbstractController {
    private final RegisterService registerService;
    private final RegisterValidator registerValidator;

    @Autowired
    public RegisterController(RegisterService registerService,  RegisterValidator registerValidator) {
        this.registerService = registerService;
        this.registerValidator = registerValidator;
    }

    @RequestMapping("/login")
    public String login(RegisterForm registerForm) {
        return "login";
    }

//    @PostMapping("/register")
//    public String register(@Valid RegisterForm registerForm,
//                           BindingResult bindingResult,
//                           Model model) {
//        if (bindingResult.hasFieldErrors("email") && registerValidator.isEmailDup(registerForm)) {
//            bindingResult.rejectValue("email", "duplicated", "이미 등록된 이메일입니다");
//        }
//        if (bindingResult.hasFieldErrors("password") && registerValidator.isdifferPassword(registerForm)) {
//            bindingResult.rejectValue("password", "different", "비밀번호가 일치하지 않습니다");
//        }
//        if (bindingResult.hasErrors()) {
//            model.addAttribute("form", "register");
//            model.addAttribute("registerForm", registerForm);
//            return "login";
//        }
//        registerService.register(registerForm);
//        return redirect("/login");
//    }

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
