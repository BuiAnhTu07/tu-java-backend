package com.k6.lesson01;

import com.k6.lesson01.service.IPaymentService;
import com.k6.lesson01.service.impl.BankTransferPaymentServiceImpl;
import com.k6.lesson01.service.impl.CreditCardPaymentServiceImpl;
import com.k6.lesson01.service.impl.MomoPaymentServiceImpl;

public class Main {
    public static void main(String[] args) {
        IPaymentService momoPayment = new MomoPaymentServiceImpl();
        momoPayment.pay();

        IPaymentService bankTransferPayment = new BankTransferPaymentServiceImpl();
        bankTransferPayment.pay();

        IPaymentService creditCardPayment = new CreditCardPaymentServiceImpl();
        creditCardPayment.pay();
    }
}