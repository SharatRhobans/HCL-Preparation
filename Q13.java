import java.util.Scanner;

public class Q13 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int totalUnits = 0;
        
        while(true) {
            System.out.print("Enter units: ");
            int units = sc.nextInt();

            if(units < 0) {
                System.out.println("Invalid input. Try again.");
                continue;
            }
            
            totalUnits += units;
            System.out.println("Total Units: " + totalUnits);
 
            if(totalUnits > 500) {
                System.out.println("Limit exceeded. System stopped.");
                break;
            }
        }
        
        sc.close();
    }
}