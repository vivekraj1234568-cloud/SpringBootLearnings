package com.example.SpringBootCoreDemo;

import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private PaymentService paymentService;
     public OrderService(PaymentService paymentService){
          this.paymentService=paymentService;

     }
      public void  palcedOrder(){
          paymentService.pay();
          System.out.println("order placed");
      }
}
