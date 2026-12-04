package in.strikes;

import in.strikes.payment.PaymentService;

//
public class OrderService {
     private PaymentService paymentService;

//    public void setPaymentServiceBean(PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }

         public  OrderService(PaymentService paymentService){
          this.paymentService=paymentService;
     }
     public void placedOrder(){
         paymentService.pay();
         System.out.println("order placed");
     }
}
