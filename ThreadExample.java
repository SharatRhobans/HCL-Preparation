import java.util.*;

public class ThreadExample {
    public static void main(String[] args) throws Exception {
        Mythread1 m1 = new Mythread1();
        Mythread2 m2 = new Mythread2();

        m1.start();
        m1.join();
        m2.start();
    }

    static class Mythread1 extends Thread {
        public void run() {
            for(int i=1;i<=10;i++){
                if(i%2==0){
                    System.out.println("Even: " + i);
                }
            }
        }
    }

    static class Mythread2 extends Thread {
        public void run() {
            for(int i=1;i<=10;i++){
                if(i%2!=0){
                    System.out.println("Odd: " + i);
                }
            }
        }
    }
}