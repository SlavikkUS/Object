package task4.service;

import task4.model.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class UserService {
    private Map<Integer, User> userList;

    public UserService() {
        this.userList = new HashMap<>();
    }

    public void addUser(Integer integer, User user) {
        userList.put(integer, user);
    }

    public User searchUser(String number) {
        for (User user : userList.values()) {
            if (user.number().equals(number)) {
                return user;
            }
        }
        return null;
    }

    public Map<Integer, User> deleteUser(Integer key) {
        userList.remove(key);
        return userList;
    }

    public Map<Integer, User> allUsers() {
        return userList;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Function{");
        sb.append("userList=").append(userList);
        sb.append('}');
        return sb.toString();
    }
}
