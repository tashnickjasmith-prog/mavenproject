/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quickchat;


import java.util.Scanner;

public class QuickChat {

    private static MessageStorage storage = new MessageStorage();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Load any previously stored messages from JSON on startup
        storage.loadStoredMessagesFromJSON();

        System.out.println("Welcome to QuickChat!");
        boolean running = true;

        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    sendMessageMenu();
                    break;
                case "2":
                    showSentMessages();
                    break;
                case "3":
                    disregardedMessagesMenu();
                    break;
                case "4":
                    storedMessagesMenu();
                    break;
                case "0":
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    
    private static void printMainMenu() {
        System.out.println("\n QUICKCHAT MAIN MENU ");
        System.out.println("1. Send a Message");
        System.out.println("2. View Sent Messages");
        System.out.println("3. Disregarded Messages");
        System.out.println("4. Stored Messages");
        System.out.println("0. Quit");
        System.out.print("Enter choice: ");
    }

    
    private static void sendMessageMenu() {
        System.out.println("\n Send a Message ");

        System.out.print("Enter recipient number (e.g. +27834557896): ");
        String recipient = scanner.nextLine().trim();

        System.out.print("Enter message (max 250 chars): ");
        String messageText = scanner.nextLine().trim();

        System.out.println("Select flag:");
        System.out.println("  1. Sent");
        System.out.println("  2. Stored");
        System.out.println("  3. Disregard");
        System.out.print("Choice: ");
        String flagChoice = scanner.nextLine().trim();

        String flag;
        switch (flagChoice) {
            case "1": flag = "Sent";      break;
            case "2": flag = "Stored";    break;
            case "3": flag = "Disregard"; break;
            default:
                System.out.println("Invalid flag choice.");
                return;
        }

        String result = storage.addMessage(recipient, messageText, flag);
        System.out.println("\n" + result);
    }

    
    private static void showSentMessages() {
        System.out.println("\n" + storage.displaySentMessages());
    }

    
    private static void disregardedMessagesMenu() {
        if (storage.getDisregardedMessages().isEmpty()) {
            System.out.println("\nNo disregarded messages.");
            return;
        }
        System.out.println("\n--- Disregarded Messages ---");
        for (Message m : storage.getDisregardedMessages()) {
            System.out.println(m.toString());
        }
    }

    
    private static void storedMessagesMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n====== STORED MESSAGES MENU ======");
            System.out.println("a. Display sender and recipient of all stored messages");
            System.out.println("b. Display the longest stored message");
            System.out.println("c. Search for a message by ID");
            System.out.println("d. Search messages by recipient");
            System.out.println("e. Delete a message using its hash");
            System.out.println("f. Display full stored messages report");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine().trim().toLowerCase();

            switch (choice) {
                case "a":
                    System.out.println("\n" + storage.displayAllStoredSenderRecipient());
                    break;
                case "b":
                    System.out.println("\n" + storage.displayLongestStoredMessage());
                    break;
                case "c":
                    System.out.print("Enter Message ID: ");
                    String id = scanner.nextLine().trim();
                    System.out.println("\n" + storage.searchByMessageID(id));
                    break;
                case "d":
                    System.out.print("Enter recipient number: ");
                    String recipient = scanner.nextLine().trim();
                    System.out.println("\n" + storage.searchByRecipient(recipient));
                    break;
                case "e":
                    System.out.print("Enter message hash to delete: ");
                    String hash = scanner.nextLine().trim();
                    System.out.println("\n" + storage.deleteMessageByHash(hash));
                    break;
                case "f":
                    System.out.println("\n" + storage.displayStoredReport());
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}