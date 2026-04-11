import java.util.*;

public class ExceptionHandling {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        try{
            int div=n/m;
            System.out.println("Division: "+div);
        }
        catch(ArithmeticException e){
            System.out.println("Error: Division by zero is not allowed.");
        }
        catch(InputMismatchException e){
            System.out.println("Error: Invalid input. Please enter integers.");
        }
         finally{
            System.out.println("This block will always execute.");
        }  
        sc.close(); 
    }
}
