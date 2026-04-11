abstract class Product {
    
    abstract void calculatePrice();
}

class Electronics extends Product {
    
    void calculatePrice() {
        int price = 20000;
        int tax = 2000;
        System.out.println("Electronics Price: " + (price + tax));
    }
}

class Clothing extends Product {
    
    void calculatePrice() {
        int price = 1000;
        int discount = 200;
        System.out.println("Clothing Price: " + (price - discount));
    }
}

public class Abstraction {
    public static void main(String[] args) {
        
        Product p;

        p = new Electronics();
        p.calculatePrice();

        p = new Clothing();
        p.calculatePrice();
    }
}