import java.util.*;

public class Q5{
    public static void  main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n>=90){
            System.out.print("Grade A");
        }
        else if(n>=75 && n<=89){
            System.out.print("Grade B");
        }
        else if(n<=74 && n>=50){
            System.out.print("Grade C");
        }
        else{
            System.out.print("fail");
        }
        sc.close();
    }
}