package in.strikes.Service;

import in.strikes.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserSerivce {
    private Map<Integer, User>  userDB;

    public  UserSerivce(){
        userDB= new HashMap<>();
    }
     public User createUser(User userReq){
        userDB.put(userReq.getId(),userReq);
         return userReq;
     }
      public List<User> getAllUsers(){
        List<User> usersResp= new ArrayList<>();
         for(User user: userDB.values()){
             usersResp.add(user);
         }
          return usersResp;
      }

      public User getUserById (Integer id){
        return userDB.getOrDefault(id,null);

      }
}
