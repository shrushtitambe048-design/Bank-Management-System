import java.util.Scanner;

public class Bank {
    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;

    // Constructor
    Bank(int userId, String userName, long accountNumber, String accountType, double balance) {
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    // Display bank name
    void displayBankDetails() {
        System.out.println("Bank Name : " + bankName);
    }

    // Display user id and name
    void displayUserDetails() {
        System.out.println("UserId : " + userId);
        System.out.println("UserName : " + userName);
    }

    // Display account number, type, and balance
    void displayAccountDetails() {
        System.out.println("Account number : " + accountNumber);
        System.out.println("Account type : " + accountType);
        System.out.println("Current Balance : " + balance);
    }

    // Return a full account summary string
    String accountSummary() {
        String accountSummary = "Bank name: " + bankName
                + "\nUser Name : " + userName
                + "\nAccount Number : " + accountNumber
                + "\nAccount Type : " + accountType
                + "\nAccount Balance : " + balance;
        return accountSummary;
    }

    // Check whether current balance meets minimum balance requirement
    boolean hasMinimumBalance(double minimumBalance) {
        if (balance >= minimumBalance) {
            return true;
        }
        return false;
    }
}