package in.strikes;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;


public class OrderService {
    public  OrderService(){
        System.out.println("OrderService Created");
    }
     public void placeOrder(){
         System.out.println("order placed");


     }
}
