/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quickchat;



import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import java.io.FileWriter;


import java.io.FileWriter;


import java.util.ArrayList;


public class MessageStorage {

 
    private ArrayList<Message> sentMessages        = new ArrayList<>();
    private ArrayList<Message> disregardedMessages = new ArrayList<>();
    private ArrayList<Message> storedMessages      = new ArrayList<>();
    private ArrayList<String>  messageHashes       = new ArrayList<>();
    private ArrayList<String>  messageIDs          = new ArrayList<>();

    private static final String JSON_FILE = "stored_messages.json";

    
    public String addMessage(String recipient, String messageText, String flag) {

        if (!Message.checkRecipientCell(recipient)) {
            return "Invalid recipient. Must start with + and be ≤ 13 characters.";
        }
        if (!Message.checkMessageLength(messageText)) {
            return "Message too long. Maximum 250 characters allowed.";
        }

        Message msg = new Message(recipient, messageText, flag);

        switch (flag.toLowerCase()) {
            case "sent":
                sentMessages.add(msg);
                break;
            case "stored":
                storedMessages.add(msg);
                saveStoredMessagesToJSON();   // persist immediately
                break;
            case "disregard":
                disregardedMessages.add(msg);
                break;
            default:
                return "Invalid flag. Use: Sent, Stored, or Disregard.";
        }

        messageHashes.add(msg.getMessageHash());
        messageIDs.add(msg.getMessageID());

        return "Message successfully " + flag + ".\n" + msg.returnMessageHash();
    }

   
    public String displaySentMessages() {
        if (sentMessages.isEmpty()) return "No sent messages.";
        StringBuilder sb = new StringBuilder("--- Sent Messages ---\n");
        for (Message m : sentMessages) sb.append(m.toString()).append("\n");
        return sb.toString();
    }

    
    public String displayDisregardedMessages() {
        if (disregardedMessages.isEmpty()) return "No disregarded messages.";
        StringBuilder sb = new StringBuilder("--- Disregarded Messages ---\n");
        for (Message m : disregardedMessages) sb.append(m.toString()).append("\n");
        return sb.toString();
    }

   
    /** a. Display sender / recipient of every stored message. */
    public String displayAllStoredSenderRecipient() {
        if (storedMessages.isEmpty()) return "No stored messages found.";
        StringBuilder sb = new StringBuilder("--- Stored Messages (Sender / Recipient) ---\n");
        for (Message m : storedMessages) {
            sb.append("Recipient : ").append(m.getRecipient())
              .append(" | Message ID : ").append(m.getMessageID())
              .append("\n");
        }
        return sb.toString();
    }

    /** b. Display the longest stored message. */
    public String displayLongestStoredMessage() {
        if (storedMessages.isEmpty()) return "No stored messages found.";
        Message longest = storedMessages.get(0);
        for (Message m : storedMessages) {
            if (m.getMessageText().length() > longest.getMessageText().length()) {
                longest = m;
            }
        }
        return "Longest stored message:\nRecipient : " + longest.getRecipient()
             + "\nMessage   : " + longest.getMessageText();
    }

    /** c. Search by message ID — returns recipient + message. */
    public String searchByMessageID(String id) {
        for (Message m : getAllMessages()) {
            if (m.getMessageID().equals(id)) {
                return "Message found:\nRecipient : " + m.getRecipient()
                     + "\nMessage   : " + m.getMessageText();
            }
        }
        return "Message ID not found: " + id;
    }

    /** d. Search all messages for a particular recipient. */
    public String searchByRecipient(String recipient) {
        StringBuilder sb = new StringBuilder();
        for (Message m : getAllMessages()) {
            if (m.getRecipient().equals(recipient)) {
                sb.append(m.getMessageText()).append("\n");
            }
        }
        if (sb.length() == 0) return "No messages found for recipient: " + recipient;
        return "Messages for " + recipient + ":\n" + sb.toString().trim();
    }

    /** e. Delete a message using its hash. */
    public String deleteMessageByHash(String hash) {
        ArrayList<ArrayList<Message>> allLists = new ArrayList<>();
        allLists.add(sentMessages);
        allLists.add(storedMessages);
        allLists.add(disregardedMessages);

        for (ArrayList<Message> list : allLists) {
            for (int i = 0; i < list.size(); i++) {
                Message m = list.get(i);
                if (m.getMessageHash().equals(hash)) {
                    String text = m.getMessageText();
                    String id   = m.getMessageID();
                    list.remove(i);
                    messageHashes.remove(hash);
                    messageIDs.remove(id);
                    if (list == storedMessages) saveStoredMessagesToJSON();
                    return "Message: \"" + text + "\" successfully deleted.";
                }
            }
        }
        return "Hash not found: " + hash;
    }

    /** f. Display a full report of all stored messages. */
    public String displayStoredReport() {
        if (storedMessages.isEmpty()) return "No stored messages found.";
        StringBuilder sb = new StringBuilder("===== STORED MESSAGES REPORT =====\n");
        for (Message m : storedMessages) {
            sb.append("----------------------------------\n");
            sb.append("Message Hash : ").append(m.getMessageHash()).append("\n");
            sb.append("Message ID   : ").append(m.getMessageID()).append("\n");
            sb.append("Recipient    : ").append(m.getRecipient()).append("\n");
            sb.append("Message      : ").append(m.getMessageText()).append("\n");
            sb.append("Flag         : ").append(m.getFlag()).append("\n");
        }
        sb.append("==================================\n");
        return sb.toString();
    }

   

    // Saves each stored message as one JSON line — no external library needed.
    // Format: {"messageID":"...","recipient":"...","message":"...","flag":"...","messageHash":"..."}
    public void saveStoredMessagesToJSON() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(JSON_FILE))) {
            writer.write("[");
            for (int i = 0; i < storedMessages.size(); i++) {
                Message m = storedMessages.get(i);
                writer.write("{");
                writer.write("\"messageID\":"   + "\"" + m.getMessageID()   + "\",");
                writer.write("\"recipient\":"   + "\"" + m.getRecipient()   + "\",");
                writer.write("\"message\":"     + "\"" + escape(m.getMessageText()) + "\",");
                writer.write("\"flag\":"        + "\"" + m.getFlag()        + "\",");
                writer.write("\"messageHash\":" + "\"" + m.getMessageHash() + "\"");
                writer.write("}");
                if (i < storedMessages.size() - 1) writer.write(",");
            }
            writer.write("]");
        } catch (IOException e) {
            System.out.println("Error saving JSON: " + e.getMessage());
        }
    }

    // Reads the JSON file line by line and extracts field values manually.
    // This avoids any external JSON library dependency.
    public void loadStoredMessagesFromJSON() {
        try (BufferedReader reader = new BufferedReader(new FileReader(JSON_FILE))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line.trim());
            }

            String content = sb.toString().trim();
            // Strip outer [ ]
            if (content.startsWith("[")) content = content.substring(1);
            if (content.endsWith("]"))   content = content.substring(0, content.length() - 1);

            // Split on object boundaries: },{
            String[] objects = content.split("\\},\\s*\\{");

            for (String obj : objects) {
                obj = obj.replace("{", "").replace("}", "").trim();
                if (obj.isEmpty()) continue;

                String recipient   = extractValue(obj, "recipient");
                String messageText = extractValue(obj, "message");
                String flag        = extractValue(obj, "flag");
                String savedHash   = extractValue(obj, "messageHash");
                String savedID     = extractValue(obj, "messageID");

                // Restore constructor — original hash and ID are preserved exactly
                Message m = new Message(recipient, messageText, flag);
                storedMessages.add(m);
                messageHashes.add(m.getMessageHash());
                messageIDs.add(m.getMessageID());
            }
            System.out.println("Stored messages loaded from JSON.");
        } catch (IOException e) {
            System.out.println("No existing stored messages file found.");
        }
    }

   
    private String extractValue(String jsonFragment, String key) {
        String search = "\"" + key + "\":\"";
        int start = jsonFragment.indexOf(search);
        if (start == -1) return "";
        start += search.length();
        int end = jsonFragment.indexOf("\"", start);
        return end == -1 ? "" : jsonFragment.substring(start, end);
    }

    // Escapes double quotes inside message text so the JSON stays valid.
    private String escape(String text) {
        return text.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    
    private ArrayList<Message> getAllMessages() {
        ArrayList<Message> all = new ArrayList<>();
        all.addAll(sentMessages);
        all.addAll(storedMessages);
        all.addAll(disregardedMessages);
        return all;
    }

    
    public ArrayList<Message> getSentMessages()        { return sentMessages; }
    public ArrayList<Message> getStoredMessages()      { return storedMessages; }
    public ArrayList<Message> getDisregardedMessages() { return disregardedMessages; }
    public ArrayList<String>  getMessageHashes()       { return messageHashes; }
    public ArrayList<String>  getMessageIDs()          { return messageIDs; }
}
