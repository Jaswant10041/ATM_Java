import java.util.Scanner;

public class ATM {

    public static void main(String[] args) {
        int userPin = 1234;
        double userBalance = 10420.00;
        String userName = "Mr. John";
        System.out.println("Welcome to your bank account, " + userName);

        Scanner scanner = new Scanner(System.in);
        int choice = 9;
        while (true) {
            System.out.println("\t0. Logout and Exit");
            System.out.println("\t1. View Account Balance");
            System.out.println("\t2. Withdraw Cash");
            System.out.println("\t3. Deposit Cash");
            System.out.println("\t4. Change PIN");
            System.out.print("Enter number to proceed > ");
            choice = scanner.nextInt();
            System.out.println();

            if (choice == 0) {
                System.out.println("Exiting...");
                System.out.println("You have been logged out. Thank you!\n");
                break;
            } else if (choice >= 1 && choice <= 4) {
                int numOfTries = 3;
                while (numOfTries > 0) {
                    System.out.print("Please enter your 4-digit PIN > ");
                    int inputPin = scanner.nextInt();

                    if (inputPin == userPin) {
                        System.out.println("Account authorized!\n");

                        switch (choice) {
                            case 1:
                                System.out.println("Loading Account Balance...");
                                System.out.println("Your current balance is Rs. " + userBalance + "\n");
                                break;
                            case 2:
                                System.out.println("Opening Cash Withdrawal...");

                                while (true) {
                                    System.out.print("Enter the amount you wish to withdraw > ");
                                    double withdrawAmt = scanner.nextDouble();

                                    if (withdrawAmt > userBalance) {
                                        System.out.println("Can't withdraw Rs. " + withdrawAmt);
                                        System.out.println("Please enter a lower amount!");
                                        continue;
                                    } else {
                                        System.out.println("Withdrawing Rs. " + withdrawAmt);
                                        System.out.print("Confirm? Y/N > ");
                                        String confirm = scanner.next();
                                        if (confirm.equalsIgnoreCase("Y")) {
                                            userBalance -= withdrawAmt;
                                            if (userBalance > 5000) {
                                                System.out.println("Amount withdrawn - Rs. " + withdrawAmt);
                                                System.out.println("Remaining balance - Rs. " + userBalance + "\n");
                                            } else {
                                                System.out.println("Low balance\n");
                                                System.out.println("Please enter a lower value\n");
                                            }
                                        } else {
                                            System.out.println("Cancelling transaction...");
                                            System.out.println("Transaction Cancelled!\n");
                                        }
                                        break;
                                    }
                                }
                                break;
                            case 3:
                                System.out.println("Loading Cash Deposit...");
                                System.out.print("Enter the amount you wish to deposit > ");
                                double depositAmt = scanner.nextDouble();
                                System.out.println("Depositing Rs. " + depositAmt);
                                System.out.print("Confirm? Y/N > ");
                                String confirm = scanner.next();
                                if (confirm.equalsIgnoreCase("Y")) {
                                    userBalance += depositAmt;
                                    System.out.println("Amount deposited - Rs. " + depositAmt);
                                    System.out.println("Updated balance - Rs. " + userBalance + "\n");
                                } else {
                                    System.out.println("Cancelling transaction...");
                                    System.out.println("Transaction Cancelled!\n");
                                }
                                break;
                            case 4:
                                System.out.println("Loading PIN Change...");
                                System.out.print("Enter your new PIN > ");
                                int pinNew = scanner.nextInt();
                                System.out.println("Changing PIN to " + pinNew);
                                System.out.print("Confirm? Y/N > ");
                                String confirmPinChange = scanner.next();
                                if (confirmPinChange.equalsIgnoreCase("Y")) {
                                    userPin = pinNew;
                                    System.out.println("PIN changed successfully! \n");
                                } else {
                                    System.out.println("Cancelling PIN change...");
                                    System.out.println("Process Cancelled!\n");
                                }
                                break;
                        }
                        break;
                    } else {
                        numOfTries--;
                        System.out.println("PIN incorrect! Number of tries left - " + numOfTries);
                    }
                }
                if (numOfTries == 0) {
                    System.out.println("Exiting...");
                    System.out.println("You have been logged out. Thank you!\n");
                    break;
                }
            } else {
                System.out.println("Invalid input!");
                System.out.println("\tEnter 0 to Logout and Exit!\n");
            }
        }
        scanner.close();
    }
}
