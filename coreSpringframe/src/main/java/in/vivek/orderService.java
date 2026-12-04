package in.vivek;

import in.vivek.payment.paymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

//@Component
public class orderService {

     // using field depedency injection

      private paymentService payment;


       // using setter depedency injection;
//    public void setPayment(paymentService payment) {
//        this.payment = payment;
//    }

 // using constuctor dependency injection

    //     @Autowired
     public orderService( paymentService payment){
          this .payment = payment;
     }



      public  void  placeOrder(){
          payment.pay();
          System.out.println("order palced");
      }
}
