interface Notification {
    void send();
}

class Email implements Notification {
    public void send() {
        System.out.println("Sending Email Notification");
    }
}

class SMS implements Notification {
    public void send() {
        System.out.println("Sending SMS Notification");
    }
}

class Push implements Notification {
    public void send() {
        System.out.println("Sending Push Notification");
    }
}

public class Interface {
    public static void main(String[] args) {
        
        Notification n;

        n = new Email();
        n.send();

        n = new SMS();
        n.send();

        n = new Push();
        n.send();
    }
}
