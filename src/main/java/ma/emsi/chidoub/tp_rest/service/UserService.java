package ma.emsi.chidoub.tp_rest.service;


import ma.emsi.chidoub.tp_rest.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class UserService {
    private List<User> userList;

    public UserService() {
        userList = new ArrayList<>();
        User user1=new User(1, "John Doe", "johndoe@gmail.com");
        User user2=new User(2, "Jane Smith", "janesmith@gmail.com");
        User user3=new User(3, "Alice Johnson", "alicejohnson@gmail.com");
        userList.addAll (Arrays.asList(user1,user2,user3));
    }

    public User getUser(int id) {
        for (User user : userList)
            if (user.getId() == id) {
                return user;
            }
        return null;
    }

    public void suppUser(int id) {
        for(User user : userList)
            if (user.getId() == id) {
                userList.remove(user);
            }
    }

    public List<User> getUsers() {
        return userList;
    }

    public String updateUser(int id, User user) {
        int i=0;
        for(User u : userList) {
            if (u.getId() == id) {
                userList.set(i, user);
                return "User updated";
            }
            i++;
        }
        return "User not found";
    }

    public String addUser(User user) {
        userList.add(user);
        return "User added";
    }


}
