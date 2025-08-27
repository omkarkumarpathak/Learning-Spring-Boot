package com.omkar.LearningSpringBoot;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(name="payment.provider", havingValue = "razorpay")
public class RazorpayService implements PaymentService {

    @Override
    public String pay(){
        String payment="Razorpay Payment Done";
        System.out.println("Payment from:"+payment);
        return payment;
    }
}
