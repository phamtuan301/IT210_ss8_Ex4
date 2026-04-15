package com.example.it210_ss8_ex4;

import com.example.it210_ss8_ex4.RegisterDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
public class PasswordMatchesValidator
        implements ConstraintValidator<PasswordMatches, RegisterDto> {
    @Override
    public boolean isValid(RegisterDto dto, ConstraintValidatorContext context) {
        if (dto == null) {
            return true;
        }
        String password = dto.getPassword();
        String confirm = dto.getConfirmPassword();
        if (password == null || confirm == null) {
            return true;
        }
        boolean isValid = password.equals(confirm);
        if (!isValid) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                            context.getDefaultConstraintMessageTemplate()
                    )
                    .addPropertyNode("confirmPassword")
                    .addConstraintViolation();
        }
        return isValid;
    }
}
