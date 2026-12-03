package com.k6.lesson01.homework02.Discount.service.impl;

import com.k6.lesson01.homework02.Discount.service.IDiscountPolicyService;

public class PercentageDiscountImpl implements IDiscountPolicyService {
    private final double percentage;

    public PercentageDiscountImpl(double percentage) {
        if (!Double.isFinite(percentage) || percentage <0 || percentage > 100) {
            throw new IllegalArgumentException("Invalid discount percentage. (Reference range: 0 - 100)");
        }
        this .percentage = percentage;
    }
    @Override
    public double applyDiscount(double originalPrice) {
        return originalPrice -originalPrice * percentage / 100;
    }
}
