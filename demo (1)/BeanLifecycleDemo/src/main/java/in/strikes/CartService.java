package in.strikes;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
@Component
public class CartService  implements BeanNameAware,ApplicationContextAware /*DisposableBean*//*implements InitializingBean */{
    Map<Integer,String> mp;
    public CartService(){
         mp= new HashMap<>();
        System.out.println("CartService is called");
    }
    @Override
    public void setBeanName(String name) {
        System.out.println("Bean name is "+ name);

    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("ApplicationContext name is "+ applicationContext.getClass() );
    }
    //    @Override
//    public void afterPropertiesSet() throws Exception {
//        System.out.println("Bean is ready");
//        mp.put(1,"Adtiya");
//        mp.put(2,"Rohit");
//    }


//     public void  Start(){
//         System.out.println("Bean is ready");
//          mp.put(1,"Aditya");
//           mp.put(2,"Rohit");
//
//     }
//
        @PostConstruct
         public  void start2(){
            System.out.println("Bean is ready");
            mp.put(1,"Aditya");
             mp.put(2,"Rohit");
        }

    public  void adaCart(){
        System.out.println("Added to cart");
    }
  public String getValue(int key){
         return mp.get(key);
  }
    @PreDestroy
    public  void stop(){
        mp.clear();
        System.out.println("Bean getting destory");
    }


//    @Override
//    public void destroy() throws Exception {
//         mp.clear();
//        System.out.println("Bean is Getting destroyed");
//    }
}
