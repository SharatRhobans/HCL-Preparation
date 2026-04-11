class Payment {
    void pay() {
        System.out.println("Processing Payment");
    }
}

class CreditCard extends Payment {
    void pay() {
        System.out.println("Payment using Credit Card");
    }
}

class UPI extends Payment {
    void pay() {
        System.out.println("Payment using UPI");
    }
}

class NetBanking extends Payment {
    void pay() {
        System.out.println("Payment using Net Banking");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        
        Payment p;

        p = new CreditCard();
        p.pay();

        p = new UPI();
        p.pay();

        p = new NetBanking();
        p.pay();
    }
}
