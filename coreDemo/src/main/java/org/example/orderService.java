package org.example;

import org.example.notification.emailService;

public class orderService {
     emailService notification= new emailService();
    public  void placedOrder(){
        System.out.println("Order placed");
         notification.sendNotification();
    }
}
