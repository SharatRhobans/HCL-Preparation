import java.util.*;
public class Q10{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Menu");
        System.out.println("1 - Pizza $200");
        System.out.println("2 - Burger $300");
        System.out.println("3 - Pasta $400");
        System.out.println("enter ur choice : ");
        
        int choice = sc.nextInt();
        switch(choice){
            case 1:
                System.out.print("Pizza $200");
                break;
            case 2:
                System.out.print("burger $300");
                break;
            case 3:
                System.out.print("pasta $400");
                break;
            default:
                System.out.print("invalid");
        }
        sc.close();
        
    }
}