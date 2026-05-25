/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;
import part2.mavenproject6.Message;

/**
 *
 * @author mecer
 */
public class NewEmptyJUnitTest {
    
    public NewEmptyJUnitTest() {
        



@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class MessageTest {

    @BeforeEach
    void setUp() {
        Message.resetAll();
    }

    @Test
    @Order(1)
    @DisplayName("Message ID is created and returned")
    void testMessageIDCreated() {
        Message msg = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertNotNull(msg.getMessageID(), "Message ID should not be null.");
        System.out.println("Message ID generated: " + msg.getMessageID());
    }

    @Test
    @Order(2)
    @DisplayName("Message ID is not more than 10 characters – Success")
    void testCheckMessageIDSuccess() {
        Message msg = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertTrue(msg.checkMessageID(), "Message ID should be 10 characters or fewer.");
    }

    @Test
    @Order(3)
    @DisplayName("Recipient number is correctly formatted – Success")
    void testCheckRecipientCellSuccess() {
        Message msg = new Message("+277186930", "Hello");
        String result = msg.checkRecipientCell();
        assertEquals("Cell phone number successfully captured.", result);
    }

    @Test
    @Order(4)
    @DisplayName("Recipient number too long – Failure")
    void testCheckRecipientCellFailureTooLong() {
        Message msg = new Message("+2771869300299", "Test");
        String result = msg.checkRecipientCell();
        assertEquals(
            "Cell phone number is incorrectly formatted or does not contain an international code. " +
            "Please correct the number and try again.",
            result
        );
    }

    @Test
    @Order(5)
    @DisplayName("Recipient number missing international code – Failure")
    void testCheckRecipientCellFailureNoCode() {
        Message msg = new Message("0857597588", "Test");
        String result = msg.checkRecipientCell();
        assertEquals(
            "Cell phone number is incorrectly formatted or does not contain an international code. " +
            "Please correct the number and try again.",
            result
        );
    }

    @Test
    @Order(6)
    @DisplayName("Message within 250 characters – Success: Message ready to send")
    void testSentMessageSuccess() {
        Message msg = new Message("+277186930", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message ready to send.", msg.sentMessage());
    }

    @Test
    @Order(7)
    @DisplayName("Message exceeds 250 characters – Failure with excess count")
    void testSentMessageFailure() {
        String longMsg = "a".repeat(260);
        Message msg = new Message("+277186930", longMsg);
        assertEquals("Message exceeds 250 characters by 10; please reduce the size.", msg.sentMessage());
    }

    @Test
    @Order(8)
    @DisplayName("Message hash is correct format for Test Case 1")
    void testCreateMessageHashTestCase1() {
        Message msg = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String hash = msg.getMessageHash();
        assertNotNull(hash);
        assertTrue(hash.matches("[0-9]{2}:[0-9]+:[A-Z]+"),
            "Hash should match pattern XX:count:WORDS — got: " + hash);
        assertTrue(hash.endsWith(":HITONIGHT"),
            "Hash should end with :HITONIGHT — got: " + hash);
        System.out.println("Generated hash: " + hash);
    }

    @Test
    @Order(9)
    @DisplayName("Message hash is in all caps")
    void testMessageHashIsUpperCase() {
        Message msg = new Message("+277186930", "Hi Mike, can you join us for dinner tonight?");
        String hash = msg.getMessageHash();
        assertEquals(hash, hash.toUpperCase(), "Hash should be entirely uppercase.");
    }

    @Test
    @Order(10)
    @DisplayName("MessageSent – User selected Send Message")
    void testSentMessageActionSend() {
        Message msg = new Message("+277186930", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message successfully sent.", msg.SentMessage(1));
        assertEquals(1, Message.returnTotalMessages());
    }

    @Test
    @Order(11)
    @DisplayName("MessageSent – User selected Disregard Message")
    void testSentMessageActionDisregard() {
        Message msg = new Message("+277186930", "Hi Keegan, did you receive the payment?");
        assertEquals("Press 0 to delete the message.", msg.SentMessage(2));
        assertEquals(0, Message.returnTotalMessages());
    }

    @Test
    @Order(12)
    @DisplayName("MessageSent – User selected Store Message")
    void testSentMessageActionStore() {
        Message msg = new Message("+277186930", "Store this message.");
        assertEquals("Message successfully stored.", msg.SentMessage(3));
    }

    @Test
    @Order(13)
    @DisplayName("Return total messages accumulates correctly")
    void testReturnTotalMessages() {
        Message m1 = new Message("+277186930", "First message here.");
        m1.SentMessage(1);
        Message m2 = new Message("+277186930", "Second message here.");
        m2.SentMessage(2); // disregard – should NOT increment
        assertEquals(1, Message.returnTotalMessages());
    }

    @Test
    @Order(14)
    @DisplayName("Test Case 1: Full message flow – Send")
    void testFullFlowMessage1() {
        Message msg = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertNotNull(msg.getMessageID());
        assertTrue(msg.getMessageID().length() <= 10);
        assertNotNull(msg.getMessageHash());
        assertEquals("Message ready to send.", msg.sentMessage());
        assertEquals("Message successfully sent.", msg.SentMessage(1));
        assertEquals(1, Message.returnTotalMessages());
    }

    @Test
    @Order(15)
    @DisplayName("Test Case 2: Full message flow – Discard")
    void testFullFlowMessage2() {
        Message msg = new Message("08575975889", "Hi Keegan, did you receive the payment?");
        assertEquals(
            "Cell phone number is incorrectly formatted or does not contain an international code. " +
            "Please correct the number and try again.",
            msg.checkRecipientCell()
        );
        assertEquals("Press 0 to delete the message.", msg.SentMessage(2));
        assertEquals(0, Message.returnTotalMessages());
    }
}
    }
}




    
    
    
   