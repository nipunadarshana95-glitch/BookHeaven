package controller;

import model.User;
import util.FileHandler;

import java.util.ArrayList;

public class UserController {
    private ArrayList<User> users;

    public UserController() {
        this.users = FileHandler.readUsersFromFile("users.dat");
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    public void addUser(User user) {
        users.add(user);
        FileHandler.writeUsersToFile(users, "users.dat");
    }
}
