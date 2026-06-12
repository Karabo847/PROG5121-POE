/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package prog5121poe;

import java.util.List;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Ngobeni Karabo Pasek
 */
public class MessageStoreTest {
    
    private MessageStore store;
 
    // Runs before every test - creates a fresh store and populates test data
    @Before
    public void setUp() 
    {
        store = new MessageStore();
        populateTestData();
    }
 
    // Builds the test messages and adds them to the store
    private void populateTestData() 
    {
        // Message 1-Sent
        Message m1 = new Message();
        m1.setMessageID("1000000001");
        m1.setMessageNumber(0);
        m1.setRecipient("+27834557896");
        m1.setMessageText("Did you get the cake?");
        m1.createMessageHash();
        store.addMessage(m1, "Sent");
 
        // Message 2-Stored
        Message m2 = new Message();
        m2.setMessageID("2000000002");
        m2.setMessageNumber(1);
        m2.setRecipient("+27838884567");
        m2.setMessageText("Where are you? You are late! I have asked you to be on time.");
        m2.createMessageHash();
        store.addMessage(m2, "Stored");
 
        // Message 3-Disregarded
        Message m3 = new Message();
        m3.setMessageID("3000000003");
        m3.setMessageNumber(2);
        m3.setRecipient("+27834484567");
        m3.setMessageText("Yohoooo, I am at your gate.");
        m3.createMessageHash();
        store.addMessage(m3, "Disregarded");
 
        // Message 4-Sent
        Message m4 = new Message();
        m4.setMessageID("0838884567");
        m4.setMessageNumber(3);
        m4.setRecipient("+27838884567");
        m4.setMessageText("It is dinner time !");
        m4.createMessageHash();
        store.addMessage(m4, "Sent");
 
        // Message 5-Stored
        Message m5 = new Message();
        m5.setMessageID("5000000005");
        m5.setMessageNumber(4);
        m5.setRecipient("+27838884567");
        m5.setMessageText("Ok, I am leaving without you.");
        m5.createMessageHash();
        store.addMessage(m5, "Stored");
    }
 
    @Test
    public void testSentMessagesArrayPopulated() 
    {
        assertTrue("Should contain 'Did you get the cake?'",
                store.getSentMessages().contains("Did you get the cake?"));
        assertTrue("Should contain 'It is dinner time !'",
                store.getSentMessages().contains("It is dinner time !"));
    }
 
    @Test
    public void testDisplayLongestMessage() 
    {
        assertEquals(
            "Where are you? You are late! I have asked you to be on time.",
            store.displayLongestMessage()
        );
    }
 
    @Test
    public void testSearchByMessageID() 
    {
        String result = store.searchByMessageID("0838884567");
        assertTrue("Result should contain 'It is dinner time !'",
                result.contains("It is dinner time !"));
    }
 
    @Test
    public void testSearchByRecipient() 
    {
        String result = store.searchByRecipient("+27838884567");
        assertTrue("Should contain message 2",
                result.contains("Where are you? You are late! I have asked you to be on time."));
        assertTrue("Should contain message 5",
                result.contains("Ok, I am leaving without you."));
    }
 
    @Test
    public void testDeleteByHash() 
    {
        
        String hashToDelete = null;
        for (int i = 0; i < store.getAllMessages().size(); i++) 
        {
            if (store.getAllMessages().get(i).equals(
                    "Where are you? You are late! I have asked you to be on time.")) 
            {
                hashToDelete = store.getAllHashes().get(i);
                break;
            }
        }
 
        assertNotNull("Hash for message 2 should exist", hashToDelete);
 
        String result = store.deleteByHash(hashToDelete);
        assertTrue("Should confirm deletion", result.contains("successfully deleted"));
 
        assertFalse("Deleted message should be gone from stored array",
                store.getStoredMessages().contains(
                    "Where are you? You are late! I have asked you to be on time."));
    }
 
    @Test
    public void testDisplayReport() 
    {
        String report = store.displayReport();
        assertTrue("Report should contain 'Message Hash'", report.contains("Message Hash"));
        assertTrue("Report should contain 'Recipient'",    report.contains("Recipient"));
        assertTrue("Report should contain 'Message'",      report.contains("Message"));
        assertTrue("Report should contain sent message data",
                report.contains("Did you get the cake?") ||
                report.contains("It is dinner time !"));
    }
}
 