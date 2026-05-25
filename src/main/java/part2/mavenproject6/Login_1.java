/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quickchat;
ackage quickchat;

import java.util.HashMap;
import java.util.Map;

public class Login {

    // Pre-registered users (username -> password)
    private static final Map<String, String> users = new HashMap<>();

    static {
        users.put("admin", "Admin@123");
        users.put("user1", "Pass@1234");
    }

    private boolean loggedIn = false;
    private String  currentUser = "";

    /**
     * Registers a new user.
     * Returns true if registration was successful.
     */
    public boolean registerUser(String username, String password) {
        if (username == null || username.isBlank()) return false;
        if (users.containsKey(username)) return false;
        users.put(username, password);
        return true;
    }

    /**
     * Logs a user in.
     * Returns a status message.
     */
    public String loginUser(String username, String password) {
        if (users.containsKey(username) && users.get(username).equals(password)) {
            loggedIn    = true;
            currentUser = username;
            return "Welcome to QuickChat, " + username + "!";
        }
        return "Username or password incorrect, please try again.";
    }

    public boolean isLoggedIn()    { return loggedIn; }
    public String  getCurrentUser(){ return currentUser; }
}

/**
 *
 * @author mecer
 */
class Login {

    String loginUser(String username, String password) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    boolean isLoggedIn() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
