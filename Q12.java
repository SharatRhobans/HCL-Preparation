import java.util.Scanner;

public class Q12 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
  
        System.out.print("Enter temperature: ");
        double temperatureDouble = sc.nextDouble();
      
        int temperatureInt = (int) temperatureDouble;
        
        double difference = temperatureDouble - temperatureInt;
 
        System.out.println("Temperature (Double): " + temperatureDouble);
        System.out.println("Temperature (Int): " + temperatureInt);
        System.out.println("Difference: " + difference);
        
        sc.close();
    }
}