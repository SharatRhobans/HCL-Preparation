class Bank {
    void interest() {
        System.out.println("Bank Interest");
    }
}

class SBI extends Bank {
    void interest() {
        System.out.println("SBI Interest: 6%");
    }
}

class HDFC extends Bank {
    void interest() {
        System.out.println("HDFC Interest: 7%");
    }
}

class ICICI extends Bank {
    void interest() {
        System.out.println("ICICI Interest: 6.5%");
    }
}

public class MethodOverride {
    public static void main(String[] args) {
        
        Bank b;

        b = new SBI();
        b.interest();

        b = new HDFC();
        b.interest();

        b = new ICICI();
        b.interest();
    }
}
