package com.k6.lesson01.homework02.Discount.service.impl;

import com.k6.lesson01.homework02.Discount.service.IDiscountPolicyService;

public class StudentDiscountImpl implements IDiscountPolicyService {
    private static final double STUDENT_PERCENTAGE = 15;

    @Override
    public double applyDiscount(double originalPrice) {
        return originalPrice - originalPrice * STUDENT_PERCENTAGE / 100;
    }
}
