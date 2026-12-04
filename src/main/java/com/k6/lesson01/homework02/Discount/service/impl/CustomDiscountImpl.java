package com.k6.lesson01.homework02.Discount.service.impl;

import com.k6.lesson01.homework02.Discount.service.IDiscountPolicyService;

public class CustomDiscountImpl implements IDiscountPolicyService {
    private final IDiscountPolicyService discount1;
    private final IDiscountPolicyService discount2;

    public CustomDiscountImpl (IDiscountPolicyService discount1, IDiscountPolicyService discount2) {
        this.discount1 = discount1;
        this.discount2 = discount2;
    }
    @Override
    public double applyDiscount(double originalPrice) {
        double currentPrice = discount1.applyDiscount(originalPrice);
        return discount2.applyDiscount(currentPrice);
    }
}
