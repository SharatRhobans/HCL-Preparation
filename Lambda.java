import java.util.*;
import java.util.function.Predicate;

public class Lambda {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        
        Predicate<Integer> isEligible = a -> a >= 18;
        
        if(isEligible.test(age)){
            System.out.println("Eligible for Vote");
        } else {
            System.out.println("Not Eligible for Vote");
        }
        sc.close();
    }
}