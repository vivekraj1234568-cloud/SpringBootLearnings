package in.strikes;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class PaymentService {
    // OrderService orderService;
     public PaymentService (){
           //this.orderService= orderService;
         System.out.println("Payment created");
     }
     public  void  pay(){
         System.out.println("Payment successful");

     }
}
