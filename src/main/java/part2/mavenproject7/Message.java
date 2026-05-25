/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package part2.mavenproject7;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
/**
 *
 * @author mecer
 */

public class Message {

    private String messageID;
    private int numMessagesSent;
    private String recipient;
    private String message;
    private String messageHash;

    // Shared across all instances
    private static List<Message> sentMessages = new ArrayList<>();
    private static int totalMessageCount = 0;

    // ── Constructor ──────────────────────────────────────────────────────────
    public Message(String recipient, String message) {
        this.messageID      = generateMessageID();
        this.recipient      = recipient;
        this.message        = message;
        this.numMessagesSent = totalMessageCount + 1;
        this.messageHash    = createMessageHash();
    }

    // ── Generate a random 10-digit Message ID ────────────────────────────────
    private String generateMessageID() {
        Random rnd = new Random();
        long id = (long)(rnd.nextDouble() * 9_000_000_000L) + 1_000_000_000L;
        return String.valueOf(id);
    }

    // ── checkMessageID: returns true if ID is not more than 10 characters ───
    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }

    // ── checkRecipientCell: validates length and international code (+) ──────
    public String checkRecipientCell() {
        if (recipient == null) {
            return "Cell phone number is incorrectly formatted or does not contain an international code. " +
                   "Please correct the number and try again.";
        }
        if (recipient.length() > 10) {
            return "Cell phone number is incorrectly formatted or does not contain an international code. " +
                   "Please correct the number and try again.";
        }
        if (!recipient.startsWith("+")) {
            return "Cell phone number is incorrectly formatted or does not contain an international code. " +
                   "Please correct the number and try again.";
        }
        return "Cell phone number successfully captured.";
    }

    // ── createMessageHash ────────────────────────────────────────────────────
    public String createMessageHash() {
        String idPart    = messageID.substring(0, 2);
        String countPart = String.valueOf(totalMessageCount);

        String[] words   = message.trim().split("\\s+");
        String firstWord = words[0].replaceAll("[^a-zA-Z0-9]", "");
        String lastWord  = words[words.length - 1].replaceAll("[^a-zA-Z0-9]", "");

        String hash = idPart + ":" + countPart + ":" + firstWord + lastWord;
        return hash.toUpperCase();
    }

    // ── sentMessage: validate message length ─────────────────────────────────
    public String sentMessage() {
        if (message.length() > 250) {
            int excess = message.length() - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
        return "Message ready to send.";
    }

    // ── SentMessage action: send / disregard / store ─────────────────────────
    public String SentMessage(int choice) {
        switch (choice) {
            case 1:
                totalMessageCount++;
                numMessagesSent = totalMessageCount;
                messageHash = createMessageHash();
                sentMessages.add(this);
                return "Message successfully sent.";
            case 2:
                return "Press 0 to delete the message.";
            case 3:
                storeMessage();
                return "Message successfully stored.";
            default:
                return "Invalid choice.";
        }
    }

    // ── printMessages ────────────────────────────────────────────────────────
    public static String printMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages sent yet.";
        }
        StringBuilder sb = new StringBuilder();
        for (Message m : sentMessages) {
            sb.append("Message ID  : ").append(m.messageID).append("\n");
            sb.append("Message Hash: ").append(m.messageHash).append("\n");
            sb.append("Recipient   : ").append(m.recipient).append("\n");
            sb.append("Message     : ").append(m.message).append("\n");
            sb.append("─────────────────────────────────────\n");
        }
        return sb.toString();
    }

    // ── returnTotalMessages ──────────────────────────────────────────────────
    public static int returnTotalMessages() {
        return totalMessageCount;
    }

    // ── storeMessage: saves to JSON file ─────────────────────────────────────
    public void storeMessage() {
        JSONObject obj = new JSONObject();
        obj.put("messageID",   messageID);
        obj.put("messageHash", messageHash);
        obj.put("recipient",   recipient);
        obj.put("message",     message);
        obj.put("numSent",     numMessagesSent);
        String content = null;

        JSONArray arr = new JSONArray(content);
        try {
            java.io.File f = new java.io.File("stored_messages.json");
            if (f.exists()) {
                String content = new String(java.nio.file.Files.readAllBytes(f.toPath()));
                arr = new JSONArray(content);
            }
        } catch (Exception ignored) {}

        arr.put(obj);

        try (FileWriter fw = new FileWriter("stored_messages.json")) {
            fw.write(arr.toString(2));
        } catch (IOException e) {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }

    // ── Getters ──────────────────────────────────────────────────────────────
    public String getMessageID()    { return messageID; }
    public String getRecipient()    { return recipient; }
    public String getMessage()      { return message; }
    public String getMessageHash()  { return messageHash; }
    public int getNumMessagesSent() { return numMessagesSent; }

    // ── Reset for testing ────────────────────────────────────────────────────
    public static void resetAll() {
        sentMessages.clear();
        totalMessageCount = 0;
    }
}
    

