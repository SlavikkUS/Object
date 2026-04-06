package task4.main;

import task4.model.User;
import task4.service.UserService;

import java.util.Map;

public class Main {


    public static void main(String[] args) {
        UserService function = createFunction();
        searchUser(function, "345234234");
        deleteUser(function, 1);
        showUsers(function);
    }

    protected static User createUser(String name, String number) {
        return new User(name, number);
    }

    protected static UserService createFunction() {
        UserService userService = new UserService();
        userService.addUser(1, createUser("Slava", "234325345"));
        userService.addUser(2, createUser("Olga", "124353453"));
        userService.addUser(3, createUser("Vika", "345234234"));
        return userService;
    }

    protected static void searchUser(UserService userService, String number) {
        System.out.println(userService.searchUser(number));
    }

    protected static Map<Integer, User> deleteUser(UserService userService, Integer key) {
        return userService.deleteUser(key);
    }

    protected static void showUsers(UserService userService) {
        System.out.println(userService.allUsers());
    }
}
