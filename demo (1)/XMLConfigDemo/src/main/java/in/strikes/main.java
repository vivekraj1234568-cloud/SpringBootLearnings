package in.strikes;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class main {
    public static void main(String[] args) {
         ClassPathXmlApplicationContext context= new ClassPathXmlApplicationContext("bean.xml");
        // get bean by id/name
//         OrderService orderService =(OrderService) context.getBean("orderService");
//          orderService.placedOrder();
//           OrderService orderService1= context.getBean(OrderService.class);
//            orderService.placedOrder();
//             OrderService orderService= context.getBean("orderService" ,OrderService.class);
//               orderService.placedOrder();
        UserService userService= context.getBean(UserService.class);
 context.close();



    }
}
