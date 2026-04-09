import java.util.ArrayList;

public class UserAccount {
    private String userId;
    private String pin;
    private double balance;
    private ArrayList<String> transactionHistory;

    public UserAccount(String userId, String pin, double balance) {
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
        this.transactionHistory = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }

    public boolean validatePin(String pin) {
        return this.pin.equals(pin);
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add("Deposited: Rs " + amount);
    }

    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrawn: Rs " + amount);
            return true;
        } else {
            return false;
        }
    }

    public boolean transfer(UserAccount receiver, double amount) {
        if (amount <= balance) {
            balance -= amount;
            receiver.balance += amount;
            transactionHistory.add("Transferred Rs " + amount + " to " + receiver.getUserId());
            return true;
        } else {
            return false;
        }
    }

    public ArrayList<String> getTransactionHistory() {
        return transactionHistory;
    }
}