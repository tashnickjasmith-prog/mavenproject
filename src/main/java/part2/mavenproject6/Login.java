/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2.mavenproject6;
import java .util.HashMap;
import java .util.Map;
/**
 *
 * @author mecer
 */
public class Login {
  
    private static final Map<String, String> users = new HashMap<>();

    static {
        users.put("admin", "Admin@123");
        users.put("user1", "Pass@1234");
    }

    private boolean loggedIn = false;
    private String currentUser = "";

    public boolean registerUser(String username, String password) {
        if (username == null || username.isBlank()) return false;
        if (users.containsKey(username)) return false;
        users.put(username, password);
        return true;
    }

    public String loginUser(String username, String password) {
        if (users.containsKey(username) && users.get(username).equals(password)) {
            loggedIn    = true;
            currentUser = username;
            return "Welcome to QuickChat, " + username + "!";
        }
        return "Username or password incorrect, please try again.";
    }

    public boolean isLoggedIn()     { return loggedIn; }
    public String getCurrentUser()  { return currentUser; }
}

