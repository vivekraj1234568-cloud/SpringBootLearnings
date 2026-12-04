package in.vivek;

import in.strikes.cartService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {
        ApplicationContext context= new AnnotationConfigApplicationContext(AppConfig.class);

         orderService order= context.getBean(orderService.class);
         order.placeOrder();


//        cartService cs= new cartService();
//         cs.addCart();

//         user us= context.getBean(user.class);
//        System.out.println(us.getName());


//         cartService cart= context.getBean(cartService.class);
//          cart.addCart();


    }
}