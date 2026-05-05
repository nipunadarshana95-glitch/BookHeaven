package util; // Make sure this matches the package you are using

import model.User;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class InitializeUsers {
    public static void main(String[] args) {
        ArrayList<User> users = new ArrayList<>();
        users.add(new User("cash", "pw1", "Cashier"));
        users.add(new User("mngr", "pw2", "Manager"));

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("users.dat"))) {
            oos.writeObject(users);
            System.out.println("Users have been initialized and saved to users.dat");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
