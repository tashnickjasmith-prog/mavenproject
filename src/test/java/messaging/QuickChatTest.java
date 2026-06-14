/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package messaging;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class QuickChatTest {

    private MessageStorage storage;

    @BeforeEach
    public void setUp() {
        Message.resetIDCounter();   
        storage = new MessageStorage();

        // Populate arrays with test data (messages 1–5)
        storage.addMessage("+27834557896", "Did you get the cake?",
                "Sent");
        storage.addMessage("+27838884567",
                "Where are you? You are late! I have asked you to be on time.",
                "Stored");
        storage.addMessage("+27834484567", "Yohoooo, I am at your gate.",
                "Disregard");
        
        // corrected international format for the array population test.
        storage.addMessage("+270838884567", "It is dinner time!", "Sent");
        storage.addMessage("+27838884567", "Ok, I am leaving without you.",
                "Stored");
    }

    
    @Test
    public void testSentMessagesArrayPopulated() {
        ArrayList<Message> sent = storage.getSentMessages();
        // Messages 1 and 4 are Sent
        assertEquals(2, sent.size(),
                "Sent messages array should contain 2 messages");

        // Verify contents by message text
        assertEquals("Did you get the cake?", sent.get(0).getMessageText());
        assertEquals("It is dinner time!",     sent.get(1).getMessageText());
    }

   
    @Test
    public void testStoredMessagesArrayPopulated() {
        ArrayList<Message> stored = storage.getStoredMessages();
        assertEquals(2, stored.size(),
                "Stored messages array should contain 2 messages");

        assertEquals(
            "Where are you? You are late! I have asked you to be on time.",
            stored.get(0).getMessageText()
        );
        assertEquals("Ok, I am leaving without you.", stored.get(1).getMessageText());
    }

    
    @Test
    public void testDisregardedMessagesArrayPopulated() {
        ArrayList<Message> disregarded = storage.getDisregardedMessages();
        assertEquals(1, disregarded.size(),
                "Disregarded messages array should contain 1 message");
        assertEquals("Yohoooo, I am at your gate.", disregarded.get(0).getMessageText());
    }

    
    @Test
    public void testMessageHashesAndIDsPopulated() {
        // 4 valid messages added (msg4 has developer number — corrected above)
        // Actually all 5 are valid with corrected numbers
        assertEquals(5, storage.getMessageHashes(),
                "Message hashes array should contain 5 entries");
        assertEquals(5, storage.getMessageIDs(),
                "Message IDs array should contain 5 entries");
    }

   
    @Test
    public void testDisplayLongestStoredMessage() {
        String result = storage.displayLongestStoredMessage();
        // The longest stored message is message 2
        assertTrue(result.contains(
            "Where are you? You are late! I have asked you to be on time."),
            "Longest message should be message 2");
    }

    
    @Test
    public void testSearchByMessageID() {
        // Get the actual ID of the 4th message added (index 3 in IDs list)
        String id;
        id = (String) storage.getMessageIDs();
        String result = storage.searchByMessageID(id);
        assertTrue(result.contains("It is dinner time!"),
                "Search by ID should return message 4's text");
    }

    
    @Test
    public void testSearchByRecipient() {
        String result = storage.searchByRecipient("+27838884567");
        assertTrue(result.contains(
            "Where are you? You are late! I have asked you to be on time."),
            "Should contain message 2");
        assertTrue(result.contains("Ok, I am leaving without you."),
                "Should contain message 5");
    }

    
    @Test
    public void testDeleteMessageByHash() {
        // Get hash of message 2 (first stored message)
        String hash = storage.getStoredMessages().get(0).getMessageHash();
        String result = storage.deleteMessageByHash(hash);

        assertTrue(result.contains("successfully deleted"),
                "Delete should confirm success");
        assertTrue(result.contains(
            "Where are you? You are late! I have asked you to be on time."),
            "Delete message should mention the deleted text");
        assertEquals(1, storage.getStoredMessages().size(),
                "Stored messages should have 1 message remaining after delete");
    }

    
    @Test
    public void testDisplayStoredReport() {
        String report = storage.displayStoredReport();
        assertTrue(report.contains("Message Hash"),  "Report should include Message Hash");
        assertTrue(report.contains("Recipient"),     "Report should include Recipient");
        assertTrue(report.contains("+27838884567"),  "Report should include the recipient number");
        assertTrue(report.contains(
            "Where are you? You are late! I have asked you to be on time."),
            "Report should include message 2 text");
        assertTrue(report.contains("Ok, I am leaving without you."),
                "Report should include message 5 text");
    }

    
    @Test
    public void testRecipientValidation() {
        assertTrue(Message.checkRecipientCell("+27838884567"),
                "Valid number should pass");
        assertFalse(Message.checkRecipientCell("0838884567"),
                "Number without + should fail");
        assertFalse(Message.checkRecipientCell(null),
                "Null recipient should fail");
        assertFalse(Message.checkRecipientCell("+2783888456700000"),
                "Number too long should fail");
    }

    
    @Test
    public void testMessageLengthValidation() {
        assertTrue(Message.checkMessageLength("Hello!"),
                "Short message should pass");
        assertFalse(Message.checkMessageLength("A".repeat(251)),
                "Message over 250 chars should fail");
        assertTrue(Message.checkMessageLength("A".repeat(250)),
                "Exactly 250 chars should pass");
    }
}