package com.oraclejava.macboot.admin.form;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterForm {
    @NotNull
    @Size(min = 2, max = 30)
    private String username;
    @NotBlank
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$"
    )
    private String password;
    @NotNull
    @Email
    private String email;
    @NotNull
    private String passwordConfirm;
}
