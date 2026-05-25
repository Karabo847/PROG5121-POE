/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package prog5121poe;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

/**
 * Login class for registration and login validation.
 * @author Ngobeni Karabo Pasek
 */

public class Message {
    
    // FIELDS,all of them are private- nothing outside can change them directly
    private String messageID;
    private int messageNumber;
    private String recipient;
    private String messageText;
    private String messageHash;

    private static int totalMessagesSent = 0;
    private static String allSentMessages = "";
    
    // CONSTRUCTOR
    public Message() 
    {
        generateMessageID();
    }

    public void generateMessageID()
    {
        Random random = new Random();
        StringBuilder messageID = new StringBuilder();
        
        //first digit, 1-9 ONLY
        messageID.append(random.nextInt(9)+1);
        //then the remaining 9 digits, 0-9
        for (int i = 0; i<9; i++)
        {
             messageID.append(random.nextInt(10));
        }
             this.messageID = messageID.toString();
    }

    // checkMessageID
    public boolean checkMessageID() 
    {
        return messageID != null && messageID.length() <= 10;
    }

    //checkRecipientCell
    public String checkRecipientCell() 
    {
        if (recipient != null && recipient.matches("^\\+27\\d{9}$")) 
        {
            return "Cell phone number successfully captured.";
        }

        return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
    }
    
    // checkMessageLength
    public String checkMessageLength() 
    {
        if (messageText.length() <= 250) 
        {
            return "Message ready to send.";
        }

        int extraCharacters = messageText.length() - 250;

        return "Message exceeds 250 characters by " + extraCharacters
                + "; please reduce the size.";
    }
    
    // createMessageHash
    // Builds a unique hash for this message.
    public String createMessageHash() 
    {
        // Split the message into individual words
        String[] words = messageText.trim().split("\\s+");
        
        //remove punctuation and uppercase each word
        String firstWord = words[0].replaceAll("[^a-zA-Z0-9]", "").toUpperCase();

        String lastWord = words[words.length - 1].replaceAll("[^a-zA-Z0-9]", "").toUpperCase();

        messageHash = messageID.substring(0, 2) + ":" + messageNumber + ":" + firstWord + lastWord;

        return messageHash;
    }

    public String SentMessage(int option) 
    {
        //Use a switch statement to handle each option cleanly.
        switch(option)
        {
            case 1:
                    totalMessagesSent++;
                    allSentMessages+= "Message ID: " + messageID + "\n"
                                    + "Message Hash: "+ messageHash +"\n"
                                    + "Recipient: " + recipient + "\n"
                                    + "Message: " + messageText + "\n\n";
                return "Message successfully sent.";
            case 2: //Returns the delete prompt message
                return "Press 0 to delete the message.";
            case 3://Calls storeMessage() to save to JSON file & Returns success message
                storeMessage();
                return "Message successfully stored.";
            default:
                return "Invalid option selected.";
        }
    } 
    
    // printMessages
    public String printMessages() 
    {
        return allSentMessages;
    }
    
    // returnTotalMessagess
    public int returnTotalMessagess() 
    {
        return totalMessagesSent;
    }
    
    //Ai part below with reference
    public void storeMessage() 
    {
        /*
         * JSON/FileWriter reference:
         * Oracle. n.d. FileWriter (Java Platform SE 8).
         * Available at:
         * https://docs.oracle.com/javase/8/docs/api/java/io/FileWriter.html
         *
         * JSON format reference:
         * ECMA International. 2017. The JSON Data Interchange Syntax.
         * Available at:
         * https://www.ecma-international.org/publications-and-standards/standards/ecma-404/
         */

        try 
        {
            FileWriter writer = new FileWriter("storedMessages.json", true);

            writer.write("{\n");
            writer.write("  \"messageID\": \"" + escapeJson(messageID) + "\",\n");
            writer.write("  \"messageHash\": \"" + escapeJson(messageHash) + "\",\n");
            writer.write("  \"recipient\": \"" + escapeJson(recipient) + "\",\n");
            writer.write("  \"message\": \"" + escapeJson(messageText) + "\"\n");
            writer.write("}\n");

            writer.close();

        } 
        catch (IOException e) 
        {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }
    

    private String escapeJson(String value)
    {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
    //end here

    public String getMessageID() 
    {
        return messageID;
    }

    public void setMessageID(String messageID) 
    {
        this.messageID = messageID;
    }

    public int getMessageNumber() 
    {
        return messageNumber;
    }

    public void setMessageNumber(int messageNumber) 
    {
        this.messageNumber = messageNumber;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) 
    {
        this.recipient = recipient;
    }

    public String getMessageText() 
    {
        return messageText;
    }

    public void setMessageText(String messageText) 
    {
        this.messageText = messageText;
    }

    public String getMessageHash() 
    {
        return messageHash;
    }

    public void setMessageHash(String messageHash) 
    {
        this.messageHash = messageHash;
    }
}