package in.YashPratapStrikes.service;

import in.YashPratapStrikes.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {

    private Map<Integer, User> userDB;

    public UserService(){
        userDB = new HashMap<>();
    }

    public User createUser(User userRequest) {
        if(userDB.containsKey(userRequest.getId())){
            return null;
        }
        userDB.put(userRequest.getId(), userRequest);
        return userRequest;
    }

    public List<User> getAllUsers(){
        return new ArrayList<>(userDB.values());
    }

    public User getUserById(Integer id){
        return userDB.getOrDefault(id, null);
    }

    public User updateUserById(Integer id, User userUpdateReq){
        if(userDB.get(id) == null){
            return null;
        }
        userDB.put(id, userUpdateReq);
        return userDB.get(id);
    }

    public boolean deleteUser(Integer id){
        if(!userDB.containsKey(id)){
            return false;
        }
        userDB.remove(id);
        return true;
    }
}
