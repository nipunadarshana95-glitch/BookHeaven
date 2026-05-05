package controller;

import view.CashierDashboard;
import view.LoginScreen;
import view.ManagerDashboard;
import model.User;
import util.FileHandler;

import javax.swing.*;
import java.util.ArrayList;

public class LoginController {
    private LoginScreen loginScreen;
    private ArrayList<User> users;

    public LoginController(LoginScreen loginScreen) {
        this.loginScreen = loginScreen;
        this.users = FileHandler.readUsersFromFile("users.dat");
    }

    public void handleLogin(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                if ("Manager".equals(user.getRole())) {
                    ManagerDashboard managerDashboard = new ManagerDashboard();
                    managerDashboard.setVisible(true);
                } else {
                    CashierDashboard cashierDashboard = new CashierDashboard();
                    cashierDashboard.setVisible(true);
                }
                loginScreen.dispose();
                return;
            }
        }
        JOptionPane.showMessageDialog(loginScreen, "Invalid username or password", "Error", JOptionPane.ERROR_MESSAGE);
    }
}
