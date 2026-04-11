import java.util.*;

public class SmallestHeap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        PriorityQueue<Integer> heap = new PriorityQueue<>();

        for(int i=0;i<n;i++){
            heap.add(sc.nextInt());
        }

        System.out.println("Smallest Element: " + heap.peek());
    }
}