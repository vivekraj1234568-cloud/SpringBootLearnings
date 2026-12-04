package in.strikes;

import org.springframework.stereotype.Component;

@Component
public class OrderService {
     private PaymentService paymentService;
      public  OrderService (PaymentService paymentService){
           this.paymentService= paymentService;
      }
       public void placedOrder(){
           paymentService.pay();
           System.out.println("order place");
       }

}
