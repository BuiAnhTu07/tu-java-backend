package com.k6.lesson0;

import com.k6.lesson0.service.IPaymentService;
import com.k6.lesson0.service.impl.BankTransferPaymentServiceImpl;
import com.k6.lesson0.service.impl.CreditCardPaymentServiceImpl;
import com.k6.lesson0.service.impl.MomoPaymentServiceImpl;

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