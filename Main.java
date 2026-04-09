public class Main {
    public static void main(String[] args) {

        // Create user accounts
        UserAccount user1 = new UserAccount("user123", "1234", 10000);
        UserAccount user2 = new UserAccount("user456", "5678", 5000);

        // Start ATM
        ATM atm = new ATM(user1, user2);
        atm.start();
    }
}