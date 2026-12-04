package in.strikes;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@ComponentScan
public class AppConfig {
      @Bean
     public  OrderService getOrder(){
       return new OrderService();
}
 @Bean
    public OrderService getOrder2(){
           return new OrderService();
 }

}
