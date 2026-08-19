import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String bankName = scanner.nextLine();
        int userId = scanner.nextInt();
        scanner.nextLine();
        String userName = scanner.nextLine();
        long accountNumber = scanner.nextLong();
        scanner.nextLine();
        String accountType = scanner.nextLine();
        double openingBalance = scanner.nextDouble();

        Bank bank = new Bank(userId, userName, accountNumber, accountType, openingBalance);
        bank.bankName = bankName;

        int choice;
        do {
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    bank.displayBankDetails();
                    break;

                case 2:
                    bank.displayUserDetails();
                    break;

                case 3:
                    bank.displayAccountDetails();
                    break;

                case 4:
                    String accountSummary = bank.accountSummary();
                    System.out.println(accountSummary);
                    break;

                case 5:
                    double minimumBalance = scanner.nextDouble();
                    boolean isMaintained = bank.hasMinimumBalance(minimumBalance);
                    if (isMaintained) {
                        System.out.println("Minimum balance is maintained.");
                    } else {
                        System.out.println("Minimum balance is not maintained.");
                    }
                    break;

                case 6:

                    break;

                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        } while (choice != 6);

        scanner.close();
    }
}
