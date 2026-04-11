import java.util.*;

public class Q4{
    public static void main(String[] args){
         Scanner sc=new Scanner(System.in);
        System.out.println("Choose");
        int choice = sc.nextInt();
        switch(choice){
            case 1:
                System.out.print("Sunday");
                break;
            case 2:
                System.out.print("Monday");
                break;
            case 3:
                System.out.print("Tuesday");
                break;
            case 4:
                System.out.print("Wednesday");
                break;
            case 5:
                System.out.print("Thursday");
                break;
            case 6:
                System.out.print("Friday");
                break;
            case 7:
                System.out.print("Saturday");
                break;
            default:
                System.out.print("Invalid");
        }
        sc.close();
    }
}
