/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.progfinalpart3;

/**
 *
 * @author Merriam
 */
import java.beans.*;

/**
 *
 * @author Kamogelo
 */
import java.util.Random;
import java.util.Scanner;

public class QuickChat {

    static Scanner input = new Scanner(System.in);

    static String storedUsername;
    static String storedPassword;
    static String firstName;
    static String lastName;

    static int totalMessagesSent = 0;

    // ================= LOGIN CLASS =================

    static class Login {

        public boolean checkUserName(String username) {
            return username.contains("_") && username.length() <= 5;
        }

        public boolean checkPasswordComplexity(String password) {
            return password.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$");
        }

        public boolean checkCellPhoneNumber(String cell) {
            return cell.matches("^\\+27\\d{9}$");
        }

        public String registerUser(String username, String password, String cell) {

            if (!checkUserName(username)) {
                return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
            }

            if (!checkPasswordComplexity(password)) {
                return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
            }

            if (!checkCellPhoneNumber(cell)) {
                return "Cell phone number incorrectly formatted or does not contain international code.";
            }

            storedUsername = username;
            storedPassword = password;

            return "User successfully registered.";
        }

        public boolean loginUser(String username, String password) {
            return storedUsername.equals(username)
                    && storedPassword.equals(password);
        }

        public String returnLoginStatus(boolean success) {

            if (success) {
                return "Welcome " + firstName + ", "
                        + lastName
                        + " it is great to see you again.";
            }

            return "Username or password incorrect, please try again.";
        }
    }

    // ================= MESSAGE CLASS =================

    static class Message {

        private String messageID;
        private int messageNumber;
        private String recipient;
        private String message;
        private String messageHash;

        public Message(int messageNumber, String recipient, String message) {

            this.messageNumber = messageNumber;
            this.recipient = recipient;
            this.message = message;

            generateMessageID();
            this.messageHash = createMessageHash();
        }

        private void generateMessageID() {

            Random random = new Random();

            long number =
                    1000000000L
                            + (long) (random.nextDouble() * 9000000000L);

            messageID = String.valueOf(number);
        }

        public boolean checkMessageID() {
            return messageID.length() == 10;
        }

        public String checkRecipientCell() {

            if (recipient.matches("^\\+27\\d{9}$")) {
                return "Cell phone number successfully captured.";
            }

            return "Cell phone number is incorrectly formatted or does not contain an international code.";
        }

        public String validateMessage() {

            if (message.length() <= 250) {
                return "Message ready to send.";
            }

            int excess = message.length() - 250;

            return "Message exceeds 250 characters by "
                    + excess
                    + ", please reduce the size.";
        }

        public String createMessageHash() {

            String[] words = message.split(" ");

            String firstWord = words[0];
            String lastWord = words[words.length - 1];

            return messageID.substring(0, 2)
                    + ":"
                    + messageNumber
                    + ":"
                    + (firstWord + lastWord).toUpperCase();
        }

        public String sendMessage(int choice) {

            switch (choice) {

                case 1:
                    totalMessagesSent++;
                    return "Message successfully sent.";

                case 2:
                    return "Press 0 to delete the message.";

                case 3:
                    return "Message successfully stored.";

                default:
                    return "Invalid option.";
            }
        }

        public void printMessage() {

            System.out.println("\n========== MESSAGE ==========");
            System.out.println("Message ID: " + messageID);
            System.out.println("Message Hash: " + messageHash);
            System.out.println("Recipient: " + recipient);
            System.out.println("Message: " + message);
            System.out.println("=============================");
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        Login login = new Login();

        System.out.println("===== QUICKCHAT REGISTRATION =====");

        System.out.print("Enter First Name: ");
        firstName = input.nextLine();

        System.out.print("Enter Last Name: ");
        lastName = input.nextLine();

        System.out.print("Enter Username: ");
        String username = input.nextLine();

        System.out.print("Enter Password: ");
        String password = input.nextLine();

        System.out.print("Enter Cell Number (+27xxxxxxxxx): ");
        String cell = input.nextLine();

        String registrationResult =
                login.registerUser(username, password, cell);

        System.out.println(registrationResult);

        if (!registrationResult.equals("User successfully registered.")) {
            return;
        }

        System.out.println("\n===== LOGIN =====");

        System.out.print("Username: ");
        String loginUser = input.nextLine();

        System.out.print("Password: ");
        String loginPass = input.nextLine();

        boolean loggedIn =
                login.loginUser(loginUser, loginPass);

        System.out.println(login.returnLoginStatus(loggedIn));

        if (!loggedIn) {
            return;
        }

        System.out.println("\nWelcome to QuickChat.");

        int option;

        do {

            System.out.println("\n1) Send Messages");
            System.out.println("2) Show Recently Sent Messages");
            System.out.println("3) Quit");

            System.out.print("Choose Option: ");
            option = Integer.parseInt(input.nextLine());

            switch (option) {

                case 1:

                    System.out.print("How many messages would you like to send? ");
                    int count = Integer.parseInt(input.nextLine());

                    for (int i = 1; i <= count; i++) {

                        System.out.println("\nMessage " + i);

                        System.out.print("Recipient (+27xxxxxxxxx): ");
                        String recipient = input.nextLine();

                        System.out.print("Message: ");
                        String messageText = input.nextLine();

                        Message msg =
                                new Message(i,
                                        recipient,
                                        messageText);

                        System.out.println(msg.checkRecipientCell());
                        System.out.println(msg.validateMessage());

                        if (!msg.validateMessage()
                                .equals("Message ready to send.")) {
                            continue;
                        }

                        System.out.println("\n1) Send");
                        System.out.println("2) Disregard");
                        System.out.println("3) Store");

                        System.out.print("Choice: ");
                        int sendChoice =
                                Integer.parseInt(input.nextLine());

                        System.out.println(
                                msg.sendMessage(sendChoice));

                        msg.printMessage();
                    }

                    System.out.println(
                            "\nTotal Messages Sent: "
                                    + totalMessagesSent);
                    break;

                case 2:
                    System.out.println("Coming Soon.");
                    break;

                case 3:
                    System.out.println("Thank you for using QuickChat.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (option != 3);
    }
}



