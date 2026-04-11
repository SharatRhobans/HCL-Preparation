package Bank.account;

public class Account {

    private String accountNumber;
    public String accountHolder;
    public String bankName;

    public Account(String accnum, String accholder, String bank) {
        this.accountNumber = accnum;
        this.accountHolder = accholder;
        this.bankName = bank;
    }
}