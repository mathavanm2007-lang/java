import java.util.Scanner;

abstract class Bank {

    abstract void payment(int amount);

    void bankName() {
        System.out.println("Welcome to SBI Bank");
    }
}

class UPI extends Bank {

    String sender = "Kumar";
    String receiver = "Ravi";

    int balance = 10000;
    int receiverBalance = 2000;

    void payment(int amount) {

        if (amount > 0 && balance >= amount) {

            balance = balance - amount;
            receiverBalance = receiverBalance + amount;

            System.out.println("\nPayment Method: UPI");
            System.out.println("Sender: " + sender);
            System.out.println("Receiver: " + receiver);
            System.out.println("Transferred Amount: Rs." + amount);
            System.out.println("Transaction Successful");

            System.out.println("Sender Balance: Rs." + balance);
            System.out.println("Receiver Balance: Rs." + receiverBalance);

        } else {
            System.out.println("Transaction Failed");
            System.out.println("Insufficient Balance or Invalid Amount");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bank b = new UPI();

        b.bankName();

        System.out.print("Enter Payment Amount: ");
        int amount = sc.nextInt();

        b.payment(amount);

        sc.close();
    }
}