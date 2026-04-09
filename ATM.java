import java.util.Scanner;

public class ATM {
    private UserAccount user;
    private UserAccount receiver;

    public ATM(UserAccount user, UserAccount receiver) {
        this.user = user;
        this.receiver = receiver;
    }

    public void start() {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Welcome to ATM =====");

        System.out.print("Enter User ID: ");
        String inputId = sc.nextLine();

        System.out.print("Enter PIN: ");
        String inputPin = sc.nextLine();

        if (user.getUserId().equals(inputId) && user.validatePin(inputPin)) {
            System.out.println("Login successful!");

            ATMOperations operations = new ATMOperations(user, receiver);
            operations.showMenu();
        } else {
            System.out.println("Invalid User ID or PIN!");
        }
    }
}