import java.time.*;
import java.util.*;
import java.util.function.Function;

public class BirthdayLambda {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Birthday (MM-DD): ");
        String birthday = sc.nextLine();
        
        Function<String, String> findBirthday = b -> {
            int currentYear = LocalDate.now().getYear();
            LocalDate date = LocalDate.parse((currentYear + 5) + "-" + b);
            return date.getDayOfWeek().toString();
        };
        
        System.out.println("Birthday day after 5 years: " + findBirthday.apply(birthday));
    }
}