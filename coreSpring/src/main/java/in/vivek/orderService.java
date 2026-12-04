package in.vivek;

import in.vivek.notification.emailService;
import in.vivek.notification.notificationService;
import in.vivek.notification.popUpNotificationService;
import in.vivek.notification.smsService;

public class orderService {
     notificationService notification = new smsService();
     public  void placeOder (){
         System.out.println("oder placed");
          notification.sendNotification();
     }
}
