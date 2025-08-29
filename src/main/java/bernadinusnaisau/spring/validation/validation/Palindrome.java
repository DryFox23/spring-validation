package bernadinusnaisau.spring.validation.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Constraint(validatedBy = {PalindromeValidator.class})
public @interface Palindrome {
    String message() default "{palindrome.message}";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
