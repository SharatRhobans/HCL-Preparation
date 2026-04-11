import java.util.*;

public class Q3{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 1st Num :");
        int n=sc.nextInt();
        System.out.print("Enter 2nd Num :");
        int m=sc.nextInt();
        System.out.println("Choose");
        System.out.println("1.Add");
        System.out.println("2.Sub");
        System.out.println("3.Mul");
        System.out.println("4.Div");
        int choice = sc.nextInt();
        switch(choice){
            case 1:
                System.out.print(n+m);
                break;
            case 2:
                System.out.print(n-m);
                break;
            case 3:
                System.out.print(n*m);
                break;
            case 4:
                System.out.print(n/m);
                break;
            default:
                System.out.print("Invalid");
        }
        sc.close();
    }
}
