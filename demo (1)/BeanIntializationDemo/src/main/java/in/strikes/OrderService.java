package in.strikes;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.sql.SQLOutput;
@Component

public class OrderService {
     PaymentService paymentService;
     public OrderService ( @Lazy PaymentService paymentService){
          this.paymentService = paymentService;
         System.out.println("Order created");
     }
      public   void  placeOrder(){
          paymentService.pay();
          System.out.println(" order placed");
      }
}
