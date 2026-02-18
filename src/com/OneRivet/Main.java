package com.OneRivet;

import java.util.Scanner;

import com.OneRivet.Model.Entity.Account;
import com.OneRivet.Service.BankService;

public class Main {

    public static void main(String[] args) {

        BankService bankService = new BankService();
        
     // ====== PRELOAD TEST DATA ======
        try {
            bankService.createUser("U1", "Alice", "alice@email.com");
            bankService.createUser("U2", "Bob", "bob@email.com");
            bankService.createUser("U3", "Charlie", "charlie@email.com");

            bankService.createAccount("U1", 1001L, 5000.0);
            bankService.createAccount("U2", 1002L, 3000.0);
            bankService.createAccount("U3", 1003L, 7000.0);

            System.out.println("Test data loaded successfully.");
        } catch (Exception e) {
            System.out.println("Test data initialization failed: " + e.getMessage());
        }

        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println("\n===== SYSTEM MENU =====");
            System.out.println("1. Admin Login");
            System.out.println("2. User Login");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            String input = scanner.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid option. Try again.");
                continue;
            }

            switch (choice) {

                case 1:
                    handleAdmin(scanner, bankService);
                    break;

                case 2:
                    handleUser(scanner, bankService);
                    break;

                case 0:
                    running = false;
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }

    // ================= ADMIN =================
    private static void handleAdmin(Scanner scanner, BankService bankService) {

        System.out.print("Enter admin username: ");
        String username = scanner.nextLine();

        System.out.print("Enter admin password: ");
        String password = scanner.nextLine();

        if (!username.equals("admin") || !password.equals("1234")) {
            System.out.println("Invalid admin credentials.");
            return;
        }

        boolean adminRunning = true;

        while (adminRunning) {

            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Create User");
            System.out.println("2. Delete User");
            System.out.println("3. Create Account");
            System.out.println("4. Delete Account");
            System.out.println("5. View All Users");
            System.out.println("6. View All Accounts");
            System.out.println("7. Find User By Id");
            System.out.println("8. Find Account By Id");
            System.out.println("9. Update User");
            System.out.println("10. Update Account");
            System.out.println("0. Logout");
            System.out.print("Choose option: ");

            String input = scanner.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid option. Try again.");
                continue;
            }

            try {

                switch (choice) {

                    case 1:
                        System.out.print("Enter User ID: ");
                        String id = scanner.nextLine();

                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine();

                        bankService.createUser(id, name, email);
                        System.out.println("User created.");
                        break;

                    case 2:
                        System.out.print("Enter User ID: ");
                        bankService.deleteUser(scanner.nextLine());
                        System.out.println("User deleted.");
                        break;

                    case 3:
                    	 System.out.print("Enter User ID: ");
                       String userId = scanner.nextLine();

                       System.out.print("Enter Account Number: ");
                       long accNo = scanner.nextLong();

                       System.out.print("Enter Initial Balance: ");
                       double balance = scanner.nextDouble();
                       scanner.nextLine();

                       Account account = bankService.createAccount(userId, accNo, balance);
                       System.out.println("Account Created: " + account);
                       break;

                    case 4:
                        System.out.print("Enter User ID: ");
                        bankService.deleteAccount(scanner.nextLine());
                        System.out.println("Account deleted.");
                        break;

                    case 5:
                        System.out.println(bankService.findAllUsers());
                        break;
                        
                    case 6:
                    	System.out.println(bankService.findAllAccounts());
                        break;
                        
                    case 7:
                    	  System.out.print("Enter User ID: ");
                          System.out.println(bankService.findUserById(scanner.nextLine()));
                          break;
                          
                    case 8:
                    	 System.out.print("Enter User ID: ");
                         System.out.println(bankService.findAccountById(scanner.nextLine()));
                         break;
                         
                    case 9:
                    	System.out.print("Enter User ID: ");
                    	String savedId = scanner.nextLine();
                    	
                    	System.out.print("Enter the email to change: ");
                    	String updatedEmail=scanner.next();
                    	
                    	System.out.print("Enter the name to change: ");
                    	String updatedName=scanner.next();
                    	
                    	bankService.updateUser(savedId, updatedEmail,updatedName);
                    	System.out.println("Email updated to: "+updatedEmail+" || Name updated to: "+updatedName +" of Id: "+savedId);
                    	break;
                    	
                    case 10:
                    	System.out.print("Enter User ID: ");
                    	String accountId = scanner.nextLine();
                    	
                    	System.out.print("Enter new Account Number:  ");
                    	long accountNumber = scanner.nextLong();
                    	bankService.updateAccount(accountId, accountNumber);
                    	System.out.println("Account Updated");
                    	break;

                    case 0:
                        adminRunning = false;
                        System.out.println("Admin logged out.");
                        break;

                    default:
                        System.out.println("Invalid option.");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // ================= USER =================
    private static void handleUser(Scanner scanner, BankService bankService) {

        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine();

        if (!bankService.login(userId)) {
            System.out.println("User not found.");
            return;
        }

        boolean userRunning = true;

        while (userRunning) {

            System.out.println("\n===== USER MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            
            System.out.println("0. Logout");
            System.out.print("Choose option: ");

            String input = scanner.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid option. Try again.");
                continue;
            }

            try {

                switch (choice) {

                    case 1:
                        double balance = bankService.checkBalance(userId);
                        System.out.println("Current Balance: " + balance);
                        break;

                    case 2:
                        System.out.print("Enter amount: ");
                        double depositAmount = scanner.nextDouble();
                        scanner.nextLine();

                        bankService.deposit(userId, depositAmount);
                        System.out.println("Deposit successful.");
                        double accountBalance = bankService.checkBalance(userId);
                        System.out.println("Current Balance: " + accountBalance);
                        break;

                    case 3:
                        System.out.print("Enter amount: ");
                        double withdrawAmount = scanner.nextDouble();
                        scanner.nextLine();

                        bankService.withdraw(userId, withdrawAmount);
                        System.out.println("Withdrawal successful.");
                        double accountBalance1 = bankService.checkBalance(userId);
                        System.out.println("Current Balance: " + accountBalance1);
                        break;

                    

                    case 0:
                        userRunning = false;
                        System.out.println("User logged out.");
                        break;

                    default:
                        System.out.println("Invalid option.");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
















