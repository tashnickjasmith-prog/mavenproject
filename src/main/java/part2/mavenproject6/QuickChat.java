/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package quickchat;

import java.util.Scanner;

public class QuickChat {

    public static void main(String[] args) {
        Scanner sc    = new Scanner(System.in);
        Login   login = new Login();

        System.out.println("===========================================");
        System.out.println("         Welcome to QuickChat              ");
        System.out.println("===========================================");

        // ── Login ────────────────────────────────────────────────────────────
        System.out.println("\nPlease log in to continue.");
        System.out.print("Username: ");
        String username = sc.nextLine().trim();
        System.out.print("Password: ");
        String password = sc.nextLine().trim();

        String loginResult = login.loginUser(username, password);
        System.out.println("\n" + loginResult);

        if (!login.isLoggedIn()) {
            System.out.println("Exiting QuickChat. Goodbye!");
            sc.close();
            return;
        }

        // ── How many messages? ───────────────────────────────────────────────
        int numMessages = 0;
        while (numMessages <= 0) {
            System.out.print("\nHow many messages would you like to send? ");
            try {
                numMessages = Integer.parseInt(sc.nextLine().trim());
                if (numMessages <= 0) System.out.println("Please enter a positive number.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }

        // ── Main menu loop ───────────────────────────────────────────────────
        boolean running = true;
        while (running) {
            System.out.println("\n-------------------------------------------");
            System.out.println("           QuickChat Main Menu             ");
            System.out.println("-------------------------------------------");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    sendMessages(sc, numMessages);
                    break;
                case "2":
                    System.out.println("\nComing Soon.");
                    break;
                case "3":
                    running = false;
                    System.out.println("\nTotal messages sent: " + Message.returnTotalMessages());
                    System.out.println("Thank you for using QuickChat. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1, 2, or 3.");
            }
        }

        sc.close();
    }

    // ── Collects and sends the specified number of messages ──────────────────
    private static void sendMessages(Scanner sc, int numMessages) {
        int sent = 0;
        while (sent < numMessages) {
            System.out.println("\n--- Message " + (sent + 1) + " of " + numMessages + " ---");

            // Recipient
            String recipient;
            while (true) {
                System.out.print("Recipient cell number (with international code, max 10 chars): ");
                recipient = sc.nextLine().trim();
                Message tempMsg = new Message(recipient, "test");
                String recipCheck = tempMsg.checkRecipientCell();
                if (recipCheck.equals("Cell phone number successfully captured.")) {
                    System.out.println(recipCheck);
                    break;
                } else {
                    System.out.println(recipCheck);
                }
            }

            // Message body
            String body;
            while (true) {
                System.out.print("Message (max 250 characters): ");
                body = sc.nextLine().trim();
                if (body.length() > 250) {
                    int excess = body.length() - 250;
                    System.out.println("Please enter a message of less than 250 characters.");
                    System.out.println("(Currently exceeds limit by " + excess + " characters.)");
                } else {
                    System.out.println("Message sent");
                    break;
                }
            }

            Message msg = new Message(recipient, body);

            // Send / Disregard / Store
            System.out.println("\nWhat would you like to do with this message?");
            System.out.println("1) Send Message");
            System.out.println("2) Disregard Message");
            System.out.println("3) Store Message to send later");
            System.out.print("Choose: ");

            int action = 0;
            try {
                action = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException ignored) {}

            String result = msg.SentMessage(action);
            System.out.println("\n" + result);

            // Show message details if sent
            if (action == 1) {
                System.out.println("\n── Message Details ─────────────────────");
                System.out.println("Message ID  : " + msg.getMessageID());
                System.out.println("Message Hash: " + msg.getMessageHash());
                System.out.println("Recipient   : " + msg.getRecipient());
                System.out.println("Message     : " + msg.getMessage());
            }

            // Delete option for disregard
            if (action == 2) {
                System.out.print("Press 0 to delete the message or any key to continue: ");
                String del = sc.nextLine().trim();
                if (del.equals("0")) {
                    System.out.println("Message deleted.");
                }
            }

            sent++;
        }

        System.out.println("\n── All " + numMessages + " messages processed ──");
        System.out.println("Total messages sent so far: " + Message.returnTotalMessages());
    }
}
