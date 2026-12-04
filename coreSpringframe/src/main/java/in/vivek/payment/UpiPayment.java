package in.vivek.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Component
//@Qualifier("up")
public class UpiPayment implements paymentService {
     @Override
     public  void pay() {
         System.out.println("paying by upi");
     }
}
