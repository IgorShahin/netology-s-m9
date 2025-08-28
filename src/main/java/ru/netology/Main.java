package ru.netology;

import ru.netology.account.model.CreditAccount;
import ru.netology.account.model.SimpleAccount;

public class Main {
    public static void main(String[] args) {
        demoSimpleAccount();
        demoCreditAccount();
        demoTransfer();
    }


    private static void demoSimpleAccount() {
        System.out.println("\n=== SimpleAccount Operations ===");
        SimpleAccount simpleAccount = new SimpleAccount(1000);
        System.out.println("Initial balance: " + simpleAccount.getBalance());

        System.out.println("Add 500: " + simpleAccount.add(500));
        System.out.println("Balance: " + simpleAccount.getBalance());

        System.out.println("Pay 200: " + simpleAccount.pay(200));
        System.out.println("Balance: " + simpleAccount.getBalance());

        System.out.println("Pay 2000 (should fail): " + simpleAccount.pay(2000));
        System.out.println("Balance: " + simpleAccount.getBalance());
    }

    private static void demoCreditAccount() {
        System.out.println("\n=== CreditAccount Operations ===");
        CreditAccount creditAccount = new CreditAccount(500);
        System.out.println("Initial balance: " + creditAccount.getBalance());

        System.out.println("Pay 300: " + creditAccount.pay(300));
        System.out.println("Balance: " + creditAccount.getBalance());

        System.out.println("Add 100: " + creditAccount.add(100));
        System.out.println("Balance: " + creditAccount.getBalance());

        System.out.println("Add 300 (should fail - would go positive): " + creditAccount.add(300));
        System.out.println("Balance: " + creditAccount.getBalance());

        System.out.println("Pay 300 (should fail - exceeds limit): " + creditAccount.pay(300));
        System.out.println("Balance: " + creditAccount.getBalance());
    }

    private static void demoTransfer() {
        System.out.println("\n=== Transfer Operations ===");
        SimpleAccount simpleAccount = new SimpleAccount(1000);
        CreditAccount creditAccount = new CreditAccount(500);

        System.out.println("Transfer 100 from SimpleAccount to CreditAccount: " +
                simpleAccount.transfer(creditAccount, 100));
        System.out.println("SimpleAccount balance: " + simpleAccount.getBalance());
        System.out.println("CreditAccount balance: " + creditAccount.getBalance());

        System.out.println("Transfer 500 from CreditAccount to SimpleAccount (should fail): " +
                creditAccount.transfer(simpleAccount, 500));
        System.out.println("SimpleAccount balance: " + simpleAccount.getBalance());
        System.out.println("CreditAccount balance: " + creditAccount.getBalance());
    }
}
