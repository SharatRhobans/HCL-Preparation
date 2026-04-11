import java.util.*;

public class ArrayListExample {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            list.add(sc.next());
        }
        System.out.println(list);
        int m=sc.nextInt();
        if(m>=list.size()){
            System.out.println("Index out of bounds");
        }
        else{
            System.out.println(list.get(m));
        }
    }
}
