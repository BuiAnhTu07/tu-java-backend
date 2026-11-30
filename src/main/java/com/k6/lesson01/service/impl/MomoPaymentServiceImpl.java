package com.k6.lesson01.service.impl;
import com.k6.lesson01.service.IPaymentService;

public class MomoPaymentServiceImpl implements IPaymentService {
    public MomoPaymentServiceImpl() {
    }

    public void pay() {
        System.out.println("Momo payment: 15000 VNĐ");
    }
}
