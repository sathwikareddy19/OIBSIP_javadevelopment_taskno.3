import java.util.Scanner;

public class ATMOperations {
    private UserAccount user;
    private UserAccount receiver; // For transfer

    public ATMOperations(UserAccount user, UserAccount receiver) {
        this.user = user;
        this.receiver = receiver;
    }

    public void showMenu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Quit");

            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    showTransactionHistory();
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    if (user.withdraw(withdrawAmount)) {
                        System.out.println("Withdrawal successful!");
                    } else {
                        System.out.println("Insufficient balance!");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    user.deposit(depositAmount);
                    System.out.println("Deposit successful!");
                    break;

                case 4:
                    System.out.print("Enter amount to transfer: ");
                    double transferAmount = sc.nextDouble();
                    if (user.transfer(receiver, transferAmount)) {
                        System.out.println("Transfer successful!");
                    } else {
                        System.out.println("Insufficient balance!");
                    }
                    break;

                case 5:
                    System.out.println("Current Balance: Rs " + user.getBalance());
                    break;

                case 6:
                    System.out.println("Thank you for using ATM!");
                    return;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    private void showTransactionHistory() {
        System.out.println("\n--- Transaction History ---");
        for (String transaction : user.getTransactionHistory()) {
            System.out.println(transaction);
        }
    }
}