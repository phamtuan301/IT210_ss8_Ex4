package com.example.it210_ss8_ex4;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;
@Documented
@Constraint(validatedBy = PasswordMatchesValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface PasswordMatches {
    String message() default "Phần nhập lại mật khẩu khác mật khẩu đã nhập";
    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
