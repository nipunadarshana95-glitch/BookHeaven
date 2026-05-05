package com.mycompany.bookheaven;

import view.LoginScreen;
import java.io.File;
import util.InitializeUsers;

public class BookHeaven { // Update the class name

    /*public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginScreen().setVisible(true);
            }
        });
    }*/
    
    public static void main(String[] args) {
        // Check if the users.dat file exists, if not, initialize it
        File usersFile = new File("users.dat");
        if (!usersFile.exists()) {
            InitializeUsers.main(args);
        }

        // Launch the login screen
        java.awt.EventQueue.invokeLater(() -> {
            new LoginScreen().setVisible(true);
        });
    }
}
