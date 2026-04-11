import java.util.*;

class Printer {

    synchronized void printDocument(String name) {
        for (int i = 1; i <= 3; i++) {
            System.out.println(name + " printing page " + i);
            try {
                Thread.sleep(500); 
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class User extends Thread {
    Printer printer;

    User(Printer printer) {
        this.printer = printer;
    }

    public void run() {
  
        printer.printDocument(Thread.currentThread().getName());
    }
}

public class PrinterThread {
    public static void main(String[] args) {

        Printer sharedPrinter = new Printer();

        User user1 = new User(sharedPrinter);
        user1.setName("User-A");

        User user2 = new User(sharedPrinter);
        user2.setName("User-B");

        User user3 = new User(sharedPrinter);
        user3.setName("User-C");

        user1.start();
        user2.start();
        user3.start();
    }
}