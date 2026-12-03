package com.k6.lesson01.homework02.Discount.service.impl;

import com.k6.lesson01.homework02.Discount.service.IDiscountPolicyService;

public class NoDiscountImpl implements IDiscountPolicyService {
    @Override
    public double applyDiscount(double originalPrice) {
        return originalPrice;
    }
}
