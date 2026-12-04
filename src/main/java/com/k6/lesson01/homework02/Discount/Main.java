package com.k6.lesson01.homework02.Discount;

import com.k6.lesson01.homework02.Discount.service.DiscountCalculator;
import com.k6.lesson01.homework02.Discount.service.IDiscountPolicyService;
import com.k6.lesson01.homework02.Discount.service.impl.*;


public class Main {
    public static  void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator();
        double originalPrice = 100000;
        IDiscountPolicyService noDiscount = new NoDiscountImpl();
        IDiscountPolicyService percentageDiscount = new PercentageDiscountImpl(10);
        IDiscountPolicyService fixeDiscount = new FixedAmountDiscountImpl(100000);
        IDiscountPolicyService studentDiscount = new StudentDiscountImpl();
        IDiscountPolicyService customDiscount = new CustomDiscountImpl(new PercentageDiscountImpl(20), new FixedAmountDiscountImpl(50000));

        System.out.println("Origin Price: " + originalPrice);
        System.out.println("No Discount: " + calculator.calculateFinalPrice(originalPrice, noDiscount));
        System.out.println("10% Discount: " + calculator.calculateFinalPrice(originalPrice, percentageDiscount));
        System.out.println("100000 VNĐ: " + calculator.calculateFinalPrice(originalPrice, fixeDiscount));
        System.out.println("Combo Discount: " + calculator.calculateFinalPrice(originalPrice, customDiscount));
        System.out.println("Student Discount: " + calculator.calculateFinalPrice(originalPrice, studentDiscount));

    }
}
