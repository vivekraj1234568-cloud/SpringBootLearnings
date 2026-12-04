package in.strikes;

import java.util.List;

public class UserService {
//      private List<String> usernames;
//     public UserService( List<String> username){
//         this .usernames= username;
//     }
//      public List<String> getUserName(){
//          return usernames;
//      }
     public UserService (){
         System.out.println("UserService created");
     }
      public  void  init(){
          System.out.println(" Post Constructor phase");
      }
       public  void cleanUp(){

           System.out.println("Pre destroy phase");
       }
}
