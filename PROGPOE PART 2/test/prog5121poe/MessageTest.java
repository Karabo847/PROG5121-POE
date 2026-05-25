package prog5121poe;

import org.junit.Test;
import static org.junit.Assert.*;

public class MessageTest {

    @Test
    public void testMessageLengthSuccess()
    {
        Message message = new Message();
        message.setMessageText("Hi Mike, can you join us for dinner tonight?");

        assertEquals("Message ready to send.", message.checkMessageLength());
    }

    @Test
    public void testMessageLengthFailure() {
        Message message = new Message();

        StringBuilder longMessage = new StringBuilder();
        for (int i = 0; i < 260; i++) 
        {
            longMessage.append("a");
        }

        message.setMessageText(longMessage.toString());

        assertEquals("Message exceeds 250 characters by 10; please reduce the size.",
                message.checkMessageLength());
    }

    @Test
    public void testCorrectRecipientCell() {
        Message message = new Message();
        message.setRecipient("+27718693002");

        assertEquals("Cell phone number successfully captured.",
                message.checkRecipientCell());
    }

    @Test
    public void testIncorrectRecipientCell() {
        Message message = new Message();
        message.setRecipient("08575975889");

        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.",
                message.checkRecipientCell());
    }

    @Test
    public void testMessageHash()
    {
        Message message = new Message();

        message.setMessageID("0012345678");
        message.setMessageNumber(0);
        message.setMessageText("Hi Mike, can you join us for dinner tonight?");

        assertEquals("00:0:HITONIGHT", message.createMessageHash());
    }

    @Test
    public void testMessageIDCreated()
    {
        Message message = new Message();
        message.generateMessageID();
        System.out.println("Message ID generated: " + message.getMessageID());

        assertTrue(message.checkMessageID());
    }

    @Test
    public void testSendMessageOption()
    {
        Message message = new Message();

        message.setMessageID("0012345678");
        message.setMessageNumber(1);
        message.setRecipient("+27718693002");
        message.setMessageText("Hi Mike, can you join us for dinner tonight?");
        message.createMessageHash();

        assertEquals("Message successfully sent.", message.SentMessage(1));
    }

    @Test
    public void testDisregardMessageOption() {
        Message message = new Message();

        assertEquals("Press 0 to delete the message.", message.SentMessage(2));
    }

    @Test
    public void testStoreMessageOption() {
        Message message = new Message();

        message.setMessageID("0012345678");
        message.setMessageNumber(1);
        message.setRecipient("+27718693002");
        message.setMessageText("Hi Mike, can you join us for dinner tonight?");
        message.createMessageHash();

        assertEquals("Message successfully stored.", message.SentMessage(3));
    }
}