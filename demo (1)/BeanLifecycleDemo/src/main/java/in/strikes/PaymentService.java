package in.strikes;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

import javax.swing.plaf.PanelUI;
@Component
public class PaymentService {

      public void pay(){
          System.out.println("payment successful");
      }
}
