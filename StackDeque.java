import java.util.*;

public class StackDeque {
    public static void main(String[] args) {
        Deque<Integer> s= new ArrayDeque<>();
        s.push(10);
        s.push(20);
        s.push(30);
        s.pop();
        System.out.println(s);
    }
}
