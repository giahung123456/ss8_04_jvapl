package com.example.ss8.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PasswordMatchingValidator.class)
@Target({ElementType.TYPE}) // TYPE nghĩa là áp dụng cho cấp độ Class
@Retention(RetentionPolicy.RUNTIME)
public @interface PasswordMatching {
    String message() default "Mật khẩu xác nhận không khớp";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}