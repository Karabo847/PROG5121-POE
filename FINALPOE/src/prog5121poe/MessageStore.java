/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog5121poe;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Ngobeni Karabo Pasek
 */
public class MessageStore {
    
    String FILE_NAME = "stored_messages.txt";
    
    //arrays for sent messages
    private List<String> sentMessages;
    private List<String> sentRecipients;
    private List<String> sentHashes;
    private List<String> sentIDs;
    
    //arrays for stored messages
    private List<String> storedMessages;
    private List<String> storedRecipients;
    private List<String> storedHashes;
    private List<String> storedIDs;

    //arrays for disregarded messages
    private List<String> disregardedMessages;
    private List<String> disregardedRecipients;
    private List<String> disregardedHashes;
    private List<String> disregardedIDs;

    //Master arrays: hold ALL messages regardless of status
    private List<String> allMessages;
    private List<String> allRecipients;
    private List<String> allHashes;
    private List<String> allIDs;
    private List<String> allStatuses;
    
    //Constructor - this initializes all arrays as empty
     public MessageStore()
     {
        sentMessages         = new ArrayList<>();
        sentRecipients       = new ArrayList<>();
        sentHashes           = new ArrayList<>();
        sentIDs              = new ArrayList<>();

        storedMessages       = new ArrayList<>();
        storedRecipients     = new ArrayList<>();
        storedHashes         = new ArrayList<>();
        storedIDs            = new ArrayList<>();

        disregardedMessages  = new ArrayList<>();
        disregardedRecipients= new ArrayList<>();
        disregardedHashes    = new ArrayList<>();
        disregardedIDs       = new ArrayList<>();

        allMessages          = new ArrayList<>();
        allRecipients        = new ArrayList<>();
        allHashes            = new ArrayList<>();
        allIDs               = new ArrayList<>();
        allStatuses          = new ArrayList<>();
    }
     public void addMessage(Message message, String status) 
    {
        if (message == null) return;

        String msg       = message.getMessageText();
        String recipient = message.getRecipient();
        String hash      = message.getMessageHash();
        String id        = message.getMessageID();

        allMessages.add(msg);
        allRecipients.add(recipient);
        allHashes.add(hash);
        allIDs.add(id);
        allStatuses.add(status);

        switch (status) {
            case "Sent":
                sentMessages.add(msg);
                sentRecipients.add(recipient);
                sentHashes.add(hash);
                sentIDs.add(id);
                break;
            case "Stored":
                storedMessages.add(msg);
                storedRecipients.add(recipient);
                storedHashes.add(hash);
                storedIDs.add(id);
                break;
            case "Disregarded":
                disregardedMessages.add(msg);
                disregardedRecipients.add(recipient);
                disregardedHashes.add(hash);
                disregardedIDs.add(id);
                break;
            default:
                break;
        }
    }
      /**
     * Reads storedMessages.json line by line and loads each entry
     * into the stored arrays. Called once on app startup.
     *
     * BufferedReader reference:
     *   Oracle. n.d. BufferedReader (Java Platform SE 8).
     *   Available at: https://docs.oracle.com/javase/8/docs/api/java/io/BufferedReader.html
     */
    public void loadStoredMessages() {

    try 
    {
        BufferedReader reader = new BufferedReader(new FileReader("StroredMessages.json"));
        String line;
        
        //temp holder for the current JSON block
        String tempID = "";
        String tempHash = "";
        String tempRecipient = "";
        String tempMsg = "";
        
        while ((line = reader.readLine()) != null) 
        {
            line = line.trim();
            if (line.equals("{"))
            {
                //start a new block and reset the temp holders
                tempID = ""; tempHash = ""; tempRecipient = ""; tempMsg = "";
            }
            else if (line.startsWith("\"messageID\""))
            {
                tempID = extractJsonValue(line);
            }
            else if (line.startsWith("\"messageHash\""))
            {
                tempHash = extractJsonValue(line);
            }
            else if (line.startsWith("\"recepient\""))
            {
                tempRecipient = extractJsonValue(line);
            }
            else if (line.startsWith("\"message\""))
            {
                tempMsg = extractJsonValue(line);
            }
            else if (line.equals("}")) 
            {
                storedMessages.add(tempMsg);
                storedRecipients.add(tempRecipient);
                storedHashes.add(tempHash);
                storedIDs.add(tempID);
                
                allMessages.add(tempMsg);
                allRecipients.add(tempRecipient);
                allHashes.add(tempHash);
                allIDs.add(tempID);
                allStatuses.add("Stored");
            }
        }
        reader.close();    
    }
    catch(IOException e)
    {
        //file may not yet exist if no messages have been stored
        System.out.println("Note: Could not read stored messages file: " + e.getMessage());
    }
  }
    //AI RESEARCH
    private String extractJsonValue(String line) 
    {
        int start = line.indexOf('"', line.indexOf(':') + 1) + 1;
        int end   = line.lastIndexOf('"');
        if (start > 0 && end >= start) 
        {
            return line.substring(start, end);
        }
        return "";
    }
    
    public String displaySenderRecipient(String senderName) 
    {
        if (storedMessages.isEmpty()) 
        {
            return "No stored messages found.";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("Sender and Recipient for Stored Messages\n");
        
        for (int i = 0; i < storedMessages.size(); i++) 
        {
            sb.append("Message ").append(i + 1).append(":\n");
            sb.append("  Sender:    ").append(senderName).append("\n");
            sb.append("  Recipient: ").append(storedRecipients.get(i)).append("\n");
        }
        return sb.toString();
    }
    
    //this part finds and returns the longest message across ALL message arrays.
    public String displayLongestMessage()
    {
       if (allMessages.isEmpty()) 
        {
            return "No messages found.";
        }
       
        String longest = "";
        
        for (String msg : allMessages) 
        {
            if (msg.length() > longest.length()) 
            {
                longest = msg;
            }
        }
        return longest;
    }
    
    //this part searches all messages by ID and it also checks recipients as fallback.
    public String searchByMessageID(String searchID) 
    {
        for (int i = 0; i < allIDs.size(); i++) 
        {
            if (allIDs.get(i).equals(searchID)) 
            {
                return "Recipient: " + allRecipients.get(i)
                     + "\nMessage: "  + allMessages.get(i);
            }
        }
        for (int i = 0; i < allRecipients.size(); i++) 
        {
            if (allRecipients.get(i).equals(searchID)) 
            {
                return allMessages.get(i);
            }
        }
        return "Message ID not found.";
    }

    //this returns all sent and stored messages for a particular recipient.
    public String searchByRecipient(String recipientNumber) 
    {
        StringBuilder sb = new StringBuilder();
        boolean found = false;

        for (int i = 0; i < allRecipients.size(); i++) 
        {
            String status = allStatuses.get(i);
            if (allRecipients.get(i).equals(recipientNumber)
                && ("Sent".equals(status) || "Stored".equals(status))) 
            {
                sb.append(allMessages.get(i)).append("\n");
                found = true;
            }
        }
        return found ? sb.toString().trim() : "No messages found for recipient: " + recipientNumber;
    }

    //this part deletes a message from all arrays using its hash.
    public String deleteByHash(String hash) 
    {
       for (int i = 0; i < allHashes.size(); i++) 
       {
            if (allHashes.get(i).equalsIgnoreCase(hash)) 
            
            {
                String deletedMessage = allMessages.get(i);
                String status         = allStatuses.get(i);

                allMessages.remove(i);
                allRecipients.remove(i);
                allHashes.remove(i);
                allIDs.remove(i);
                allStatuses.remove(i);

                removeFromStatusArrays(deletedMessage, status);

                return "Message: \"" + deletedMessage + "\" successfully deleted.";
            }
        }
        return "Message hash not found.";
    }
    
    //removes a message from the correct category arrays after deletion.
    private void removeFromStatusArrays(String message, String status) 
    {
        switch (status)
        {
            case "Sent":
                int si = sentMessages.indexOf(message);
                if (si >= 0)
                {
                    sentMessages.remove(si);
                    sentRecipients.remove(si);
                    sentHashes.remove(si);
                    sentIDs.remove(si);
                }
                break;
            case "Stored":
                int sti = storedMessages.indexOf(message);
                if (sti >= 0) 
                {
                    storedMessages.remove(sti);
                    storedRecipients.remove(sti);
                    storedHashes.remove(sti);
                    storedIDs.remove(sti);
                }
                break;
            case "Disregarded":
                int di = disregardedMessages.indexOf(message);
                if (di >= 0) 
                {
                    disregardedMessages.remove(di);
                    disregardedRecipients.remove(di);
                    disregardedHashes.remove(di);
                    disregardedIDs.remove(di);
                }
                break;
            default:
                break;
        }
    }
    // Builds a full report showing sent, stored, and disregarded messages.
     public String displayReport() 
     {
        if (allMessages.isEmpty()) 
        {
            return "No messages to report.";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("\n");
        sb.append("         QUICKCHAT MESSAGE REPORT     \n");
        sb.append("\n\n");

        sb.append("--- SENT MESSAGES ---\n");
        if (sentMessages.isEmpty()) 
        {
            sb.append("  None.\n");
        } 
        else 
        {
            for (int i = 0; i < sentMessages.size(); i++) 
            {
                sb.append("  Message Hash: ").append(sentHashes.get(i)).append("\n");
                sb.append("  Recipient:    ").append(sentRecipients.get(i)).append("\n");
                sb.append("  Message:      ").append(sentMessages.get(i)).append("\n\n");
            }
        }

        sb.append("--- STORED MESSAGES ---\n");
        if (storedMessages.isEmpty()) 
        {
            sb.append("  None.\n");
        } 
        else
        {
            for (int i = 0; i < storedMessages.size(); i++)
            {
                sb.append("  Message Hash: ").append(storedHashes.get(i)).append("\n");
                sb.append("  Recipient:    ").append(storedRecipients.get(i)).append("\n");
                sb.append("  Message:      ").append(storedMessages.get(i)).append("\n\n");
            }
        }

        sb.append("--- DISREGARDED MESSAGES ---\n");
        if (disregardedMessages.isEmpty()) 
        {
            sb.append("  None.\n");
        } 
        else 
        {
            for (int i = 0; i < disregardedMessages.size(); i++) 
            {
                sb.append("  Message Hash: ").append(disregardedHashes.get(i)).append("\n");
                sb.append("  Recipient:    ").append(disregardedRecipients.get(i)).append("\n");
                sb.append("  Message:      ").append(disregardedMessages.get(i)).append("\n\n");
            }
        }

        sb.append("\n");
        return sb.toString();
    }

   //getters- usually used by unit tests
    public List<String> getSentMessages()         { return sentMessages; }
    public List<String> getSentRecipients()        { return sentRecipients; }
    public List<String> getStoredMessages()        { return storedMessages; }
    public List<String> getDisregardedMessages()   { return disregardedMessages; }
    public List<String> getAllMessages()            { return allMessages; }
    public List<String> getAllRecipients()          { return allRecipients; }
    public List<String> getAllHashes()             { return allHashes; }
    public List<String> getAllIDs()                { return allIDs; }
    public List<String> getAllStatuses()           { return allStatuses; }

    
    public int getTotalSentCount() 
    {
        return sentMessages.size();
    }


    
}
