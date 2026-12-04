package org.example.notification;

public class emailService implements NotificationService {
 @Override
    public  void sendNotification(){
        System.out.println("Email notification sent");
    }

}
