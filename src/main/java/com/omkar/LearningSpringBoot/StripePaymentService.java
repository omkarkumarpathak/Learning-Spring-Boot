package com.omkar.LearningSpringBoot;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.RestController;

@RestController
@ConditionalOnProperty(name="payment.provider", havingValue = "stripe")
public class StripePaymentService implements PaymentService{

    @Override
    public String pay(){
        String payment="Stripe Payment Done";
        System.out.println("Payment from:"+payment);
        return payment;
    }

}
