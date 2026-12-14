package com.oraclejava.macboot.admin.form;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterForm {
    @NotNull(message = "사용자명을 입력해주세요.")
    @Size(min = 2, max = 30, message = "사용자명은 2자 이상 30자 이하로 입력해주세요.")
    private String username;
    @NotBlank(message = "비밀번호를 입력해주세요.")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$",
            message = "비밀번호는 영문 대/소문자와 숫자를 포함한 8자 이상이어야 합니다."
    )
    private String password;
    @NotNull
    @Email(message = "올바른 이메일 형식을 입력해주세요.")
    private String email;
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$"
    )
    @NotNull(message = "비밀번호 확인을 입력해주세요.")
    private String passwordConfirm;
}
