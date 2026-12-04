package in.vivek;

import in.strikes.cartService;
import in.vivek.payment.cardPayment;
import in.vivek.payment.paymentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
@Configuration
 @ComponentScan
public class AppConfig {
     @Bean
     public  user createUser(){
      return new user("Aditya",56);
     }
      @Bean
     public cartService createCartServoice() {
          return new cartService();
      }
          @Bean
          public paymentService createCardPayment(){
          return new cardPayment();

          }

           @Bean
           public orderService createOrderService(paymentService payment){
          return new orderService(payment);
           }


}
