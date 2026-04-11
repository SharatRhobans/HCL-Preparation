import java.util.*;
public class Q7{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double distance = sc.nextDouble();
        double mileage= sc.nextDouble();
        double fuelprice = sc.nextDouble();
        double fuelneeded = distance/mileage;
        double total = fuelneeded*fuelprice;
        System.out.print(total);
        sc.close();
    }
}