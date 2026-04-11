import java.util.*;

public class StringrevStack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        
        Stack<Character> s = new Stack<>();

        for(int i = 0; i < str.length(); i++){
            s.push(str.charAt(i));
        }
        while(!s.isEmpty()){
            System.out.print(s.pop());
        }
    }
}