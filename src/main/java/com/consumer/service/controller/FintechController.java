package com.consumer.service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.consumer.service.clients.PaymentClient;

@RestController
@RequestMapping("/paymentconsumer")
public class FintechController {
    
    @Autowired
    private PaymentClient paymentClient;
    
    /*
    @Autowired
    private RestTemplate template;
    
    @GetMapping("/getamount/{price}")
    public String invokePaymentService(@PathVariable("price") int price) {
        String url = "http://PAYMENT-SERVICE/paymentprovider/payamount/"+ price;
        return template.getForObject(url, String.class);
    }
    */
    
    @GetMapping("/getamount/{price}")
    public String invokePaymentService(@PathVariable("price") int price) {
        return paymentClient.payAmount(price);
    }

}
