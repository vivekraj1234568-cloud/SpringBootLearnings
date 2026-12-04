package in.strikes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
     @Autowired
    private PaymentService paymentService;
//     public OrderService(PaymentService paymentService){
//          this.paymentService=paymentService;
//     }
      public  void placeOrder(){
         paymentService.pay();
          getuserDeteiles();
          System.out.println("order placed");

      }
       public void getuserDeteiles(){
           System.out.println("user details");
       }
}
