package com.k6.lesson01.homework02.Discount.service;

public class DiscountCalculator {
    public double calculateFinalPrice (double originalPrice, IDiscountPolicyService discountPolicy) {
        return discountPolicy.applyDiscount(originalPrice);
    }

}
