package com.Ss8.Ex3.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.FIELD,ElementType.MODULE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = MultipleOfTenThousandValidator.class)

public @interface MultipleOfTenThousand {
    String message()
        default "Số tiền rút phải từ 50,000 VNĐ và là bội số của 10,000 VNĐ";

     Class<?>[] groups() default  {};
    Class<? extends Payload>[] payload() default {};
}
