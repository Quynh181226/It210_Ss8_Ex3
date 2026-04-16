package com.Ss8.Ex3.annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MultipleOfTenThousandValidator implements ConstraintValidator<MultipleOfTenThousand,Long> {


    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {
        if(value == null) return true;
        if(value<50000) return false;
        return value % 10000==0;
    }
}
