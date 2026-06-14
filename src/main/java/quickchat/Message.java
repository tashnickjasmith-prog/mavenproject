/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quickchat;


import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Message {

    private String recipient;
    private String messageText;
    private String flag; 
    private String messageHash;
    private String messageID;

    
    private static int idCounter = 1;

    public Message(String recipient, String messageText, String flag) {
        this.recipient = recipient;
        this.messageText = messageText;
        this.flag = flag;
        this.messageID = generateMessageID();
        this.messageHash = generateHash(recipient + messageText + flag);
    }

    // Generates a simple numeric message ID
    private String generateMessageID() {
        return String.format("%010d", idCounter++);
    }

    // Generates an MD5 hash for the message
    private String generateHash(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hashBytes = md.digest(input.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02X", b));
            }
            // Return first 10 chars for readability
            return sb.toString().substring(0, 10);
        } catch (NoSuchAlgorithmException e) {
            return "HASH_ERROR";
        }
    }

    // Validates that a recipient number starts with + and has correct length
    public static boolean checkRecipientCell(String recipient) {
        if (recipient == null) return false;
        // Allow format like +27XXXXXXXXX (max 10 digits after +)
        return recipient.startsWith("+") && recipient.length() <= 13 && recipient.matches("\\+\\d+");
    }

    // Validates message is not too long
    public static boolean checkMessageLength(String message) {
        return message != null && message.length() <= 250;
    }

    // Returns a formatted display string for the message
    public String returnMessageHash() {
        return "Message Hash: " + messageHash
                + "\nRecipient: " + recipient
                + "\nMessage: " + messageText
                + "\nFlag: " + flag;
    }

    
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
    public String getFlag() { return flag; }
    public String getMessageHash() { return messageHash; }
    public String getMessageID() { return messageID; }

    // Reset ID counter (useful for testing)
    public static void resetIDCounter() { idCounter = 1; }

    @Override
    public String toString() {
        return "ID: " + messageID
                + " | Recipient: " + recipient
                + " | Message: " + messageText
                + " | Flag: " + flag
                + " | Hash: " + messageHash;
    }
}