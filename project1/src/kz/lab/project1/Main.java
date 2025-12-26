package kz.lab.project1;

public class Main {

    public static void main(String[] args) {

        System.out.println("Project1...");

        String cardNumber = "4111111111111111";
        long amount = 100;

        // MODE1
        TransactionInterface serviceMode1 =
                new TransactionService(TransactionMode.MODE1);

        String tx1 = serviceMode1.startTransaction(cardNumber, amount);
        System.out.println("MODE1 TransactionId: " + tx1);
        System.out.println("MODE1 Result: " +
                serviceMode1.completeTransaction(tx1, true));

        // MODE2
        TransactionInterface serviceMode2 =
                new TransactionService(TransactionMode.MODE2);

        String tx2 = serviceMode2.startTransaction(cardNumber, amount);
        System.out.println("MODE2 TransactionId: " + tx2);
        System.out.println("MODE2 Result: " +
                serviceMode2.completeTransaction(tx2, true));
    }
}
