package in.strikes;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {
    public static void main(String[] args) {
        ApplicationContext context= new AnnotationConfigApplicationContext(AppConfig.class);
     OrderService order= context.getBean(OrderService.class);
        System.out.println("payment service not created yet");
     order.placeOrder();
//      PaymentService payment = context.getBean(PaymentService.class);

    }
}