import java.util.*;

public class Q9{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n<12){
            System.out.print("100");
        }
        else if(n>=12 && n<=60){
            System.out.print("200");
        }
        else if(n>60){
            System.out.print("150");
        }
        else{
            System.out.print("Invalid");
        }
        sc.close();
    }
}