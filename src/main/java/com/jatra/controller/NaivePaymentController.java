package com.jatra.controller;

import com.jatra.service.PaymentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NaivePaymentController {

    private final PaymentService paymentService;

    public NaivePaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/naive/payment/success")
    public String success(@RequestParam String ref) {
        paymentService.markPaid(ref);
        return "Thanks! Your payment was successful.";
    }
}
