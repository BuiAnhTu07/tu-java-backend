// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.k6.lesson01.service.impl;

import com.k6.lesson01.service.IPaymentService;

public class BankTransferPaymentServiceImpl implements IPaymentService {
    public BankTransferPaymentServiceImpl() {
    }

    public void pay() {
        System.out.println("Bank transfer payment: 500000 VNĐ");
    }
}
