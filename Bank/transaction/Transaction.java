package Bank.transaction;

import Bank.account.Account;

public class Transaction {

    public static void main(String[] args) {

        Account acc = new Account("123456", "John Doe", "SBI Bank");
        // System.out.println("Account Number: " + acc.accountNumber);
        // System.out.println("Account Holder: " + acc.accountHolder); 
        System.out.println("Bank Name: " + acc.bankName);
    }
}
