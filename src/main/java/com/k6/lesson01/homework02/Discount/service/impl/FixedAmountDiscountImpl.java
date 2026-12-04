package com.k6.lesson01.homework02.Discount.service.impl;

import com.k6.lesson01.homework02.Discount.service.IDiscountPolicyService;

public class FixedAmountDiscountImpl implements IDiscountPolicyService {
    private final double amount;

    public FixedAmountDiscountImpl(double amount) {
        if (!Double.isFinite(amount) || amount < 0) {
            throw new IllegalArgumentException("Invalid discount amount:");
        }
        this.amount = amount;
    }
    @Override
    public double applyDiscount(double originalPrice) {
        return Math.max(0, originalPrice - amount);
    }
}

