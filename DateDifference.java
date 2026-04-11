import java.time.LocalDate;
import java.time.Period;

public class DateDifference {
    public static void main(String[] args) {
        LocalDate date1 = LocalDate.of(2024, 1, 1);
        LocalDate date2 = LocalDate.of(2026, 4, 9);
        Period diff = Period.between(date1, date2);
        System.out.println("Difference:");
        System.out.println(diff.getYears() + " years "
                + diff.getMonths() + " months "
                + diff.getDays() + " days");
    }
}