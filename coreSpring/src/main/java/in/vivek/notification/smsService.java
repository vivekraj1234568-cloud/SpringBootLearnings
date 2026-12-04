package in.vivek.notification;

public class smsService implements  notificationService{
     @Override
    public void sendNotification(){
        System.out.println("sms notification send");
    }
}
