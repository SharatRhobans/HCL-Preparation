
class Encapsulation {
    
    private double balance;

    // Correct Constructor
    public Encapsulation(double balance) {
        this.balance = balance;
    }
    
    public void withdrawl(double amt) {
        if (amt > 0 && amt <= balance) {
            balance -= amt;
            System.out.println("Withdrawn Successfully : " + amt);
        } else {
            System.out.println("Invalid");
        }
    }

    public void deposit(double amt) {
        if (amt > 0) {
            balance += amt;
            System.out.println("Deposited Successfully : " + amt);
        } else {
            System.out.println("Invalid");
        }
    }

    public void display() {
        System.out.println("Balance : " + balance);
    }
   
    public static void main(String[] args) {
        Encapsulation m = new Encapsulation(10000);
        m.withdrawl(5000);
        m.deposit(2000);
        m.display();
    }
}