package com.example.ss8.validation;

import com.example.ss8.model.dto.UserRegistrationDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchingValidator implements ConstraintValidator<PasswordMatching, UserRegistrationDto> {

    @Override
    public boolean isValid(UserRegistrationDto dto, ConstraintValidatorContext context) {
        String password = dto.getPassword();
        String confirmPassword = dto.getConfirmPassword();

        // Bẫy NullPointerException:
        // Nếu cả hai đều null, ta coi là hợp lệ (để @NotBlank ở field xử lý lỗi rỗng)
        // Hoặc nếu một trong hai null, chắc chắn là không khớp.
        if (password == null || confirmPassword == null) {
            return false;
        }

        return password.equals(confirmPassword);
    }
}