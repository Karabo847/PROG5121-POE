/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package prog5121poe;

import java.util.Scanner;

/**
 *
 * @author Ngobeni Karabo Pasek
 */

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Login login = new Login();
        MessageStore store = new MessageStore();
        
        //REGISTRATION

        System.out.println("=== QUICKCHAT REGISTRATION ===");

        System.out.print("Enter first name: ");
        login.setFirstName(input.nextLine());

        System.out.print("Enter last name: ");
        login.setLastName(input.nextLine());
        
        //Keep asking until username is valid

        do 
        {
            System.out.print("Enter username: ");
            login.setUsername(input.nextLine());

            if (login.checkUserName())
            {
                System.out.println("Username successfully captured.");
            } else
                
            {
                System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
            }

        } while (!login.checkUserName());// keeps looping while username is INVALID
        
        //Keep asking until password is valid
        // Keep asking for password until it meets complexity rules, 8+ chars, uppercase, digit, special character

        do
        {
            System.out.print("Enter password: ");
            login.setPassword(input.nextLine());

            if (login.checkPasswordComplexity())
            {
                System.out.println("Password successfully captured.");
            } else 
            {
                System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
            }

        } while (!login.checkPasswordComplexity());
        
        //Keep asking until phone number is valid

        do {
            System.out.print("Enter cell phone number with international code: ");
            login.setCellPhoneNumber(input.nextLine());

            if (login.checkCellPhoneNumber())
            {
                System.out.println("Cell phone number successfully added.");
            } else 
            {
                System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
            }

        } while (!login.checkCellPhoneNumber());

        System.out.println(login.registerUser());
        
        //LOGIN

        System.out.println("\n=== QUICKCHAT LOGIN ===");

        boolean loginStatus;

        do 
        {
            System.out.print("Enter username: ");
            String enteredUsername = input.nextLine();

            System.out.print("Enter password: ");
            String enteredPassword = input.nextLine();

            // loginUser() compares entered details to stored details
            loginStatus = login.loginUser(enteredUsername, enteredPassword);

            // returnLoginStatus() returns the appropriate welcome or error message
            System.out.println(login.returnLoginStatus(loginStatus));

        } while (!loginStatus);
        
        // Load any messages previously stored to JSON on startup
        store.loadStoredMessages();

        
        //QUIKCHAT MENU, this is only reachecd when login is successful

        System.out.println("\nWelcome to QuickChat.");

        int menuOption = 0;
        
        // WHILE LOOP: keeps menu running until user picks quit (3)

        while (menuOption != 3) {

            System.out.println("\nPlease choose an option:");
            System.out.println("1. Send Messages");
            System.out.println("2. Show recently sent messages");
            System.out.println("3. Quit");
            System.out.println("4. Stored Messages");

            System.out.print("Option: ");
            menuOption = Integer.parseInt(input.nextLine());
            
            switch(menuOption)
            {
                case 1:
                    
                    System.out.print("How many messages would you like to send? ");
                    int numberOfMessages = Integer.parseInt(input.nextLine());
    
                    for (int i = 0; i < numberOfMessages; i++)
                    {
                         Message message = new Message();
                         
                    message.setMessageNumber(i);

                    System.out.println("\nMessage " + (i + 1));

                    System.out.println("Message ID generated: " + message.getMessageID());

                    do 
                    {
                        System.out.print("Enter recipient cell number: ");
                        message.setRecipient(input.nextLine());

                        System.out.println(message.checkRecipientCell());

                    } while (!message.checkRecipientCell().equals("Cell phone number successfully captured."));

                    do
                    {
                        System.out.print("Enter message: ");
                        message.setMessageText(input.nextLine());

                        System.out.println(message.checkMessageLength());

                    } while (!message.checkMessageLength().equals("Message ready to send."));

                    System.out.println("Message Hash: " + message.createMessageHash());

                    // Ask what to do with this message
                    System.out.println("\nChoose message action:");
                    System.out.println("1. Send Message");
                    System.out.println("2. Disregard Message");
                    System.out.println("3. Store Message to send later");

                    System.out.print("Option: ");
                    int sendOption = Integer.parseInt(input.nextLine());

                    String sentMessageResult = message.SentMessage(sendOption);
                    System.out.println(sentMessageResult);
                    
                    if (sendOption == 1)
                    {
                        store.addMessage(message, "Sent");
                    }   
                    else if (sendOption == 2)
                    {
                        store.addMessage(message, "Disregarded");
                        System.out.print("Press 0 to confirm deletion");
                        input.nextLine();   
                    }
                    else if (sendOption == 3)
                    {
                        store.addMessage(message, "Stored");
                    }
                    
                    // Print full message details after EVERY action
                    System.out.println("\nMessage ID: " + message.getMessageID());
                    System.out.println("Message Hash: " + message.getMessageHash());
                    System.out.println("Recipient:    " + message.getRecipient());
                    System.out.println("Message:      " + message.getMessageText());
            }
                    
                     // Show total sent after all messages are done
                    System.out.println("\nTotal messages sent: " + new Message().returnTotalMessagess());                  
                    break;
                case 2:
                    System.out.println("Coming soon");
                    break;
                case 3:
                    System.out.println("Goodbye");
                    break;
                default:
                    // Handles any number that isn't 1, 2, 3, or 4
                    System.out.println("Invalid option. Please select option 1, 2, 3, or 4. ");
                    break;
                    
                case 4:
                    //Stored messages menu 
                    System.out.println("\n=== STORED MESSAGES MENU ===");
                    System.out.println("1. Display sender and recepient of all stored messages");
                    System.out.println("2. Display the longest stored message");
                    System.out.println("3. Search for a message ID");
                    System.out.println("4. Search for all messages stored for a particular recepient");
                    System.out.println("5. Delete a message using hash");
                    System.out.println("6. Display a full message report");
                    System.out.println("7. Back to main menu");
                    
                    System.out.print("Choose an option: ");
                    String subOption = input.nextLine().trim();
                    
                    switch (subOption)
                    {
                        case "1":
                            System.out.println(store.displaySenderRecipient(
                                login.getFirstName() + " " + login.getLastName()));
                            break;
                        case "2":
                            System.out.println("Longest message:\n" + store.displayLongestMessage());
                            break;
                        case "3":
                            System.out.print("Enter Message ID to search: ");
                            System.out.println(store.searchByMessageID(input.nextLine().trim()));
                            break;
                        case "4":
                            System.out.print("Enter recipient cell number to search: ");
                            System.out.println(store.searchByRecipient(input.nextLine().trim()));
                            break;
                        case "5":
                            System.out.print("Enter message hash to delete: ");
                            System.out.println(store.deleteByHash(input.nextLine().trim()));
                            break;
                        case "6":
                            System.out.println(store.displayReport());
                            break;
                        case "7":
                            break;
                        default:
                            System.out.println("Invalid option. Please enter (1-7).");
                            break;
                    }
            }
        }

        //close scanner
        input.close();
    }
}