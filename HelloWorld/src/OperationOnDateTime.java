import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class OperationOnDateTime {
    public static void main(String[] args) {

        LocalDate currentDate = LocalDate.now();
        LocalTime currentTime = LocalTime.now();
        LocalDateTime currentDateTime = LocalDateTime.now();
        System.out.println("Current Date: " + currentDate);
        System.out.println("Current Time: " + currentTime);
        System.out.println("Current DateTime: " + currentDateTime);

        LocalDate nextWeek = currentDate.plusWeeks(1);
        LocalDate lastMonth = currentDate.minusMonths(1);
        System.out.println("\nNext Week: " + nextWeek);
        System.out.println("Last Month: " + lastMonth);

        LocalDate startDate = LocalDate.of(2025, 1, 1);
        LocalDate endDate = LocalDate.of(2025, 11, 7);
        Period periodBetween = Period.between(startDate, endDate);
        System.out.println("Period Between: " + periodBetween.getMonths() + " months and " + periodBetween.getDays() + " days");

        
        LocalTime start = LocalTime.of(9, 0,9);
        LocalTime end = LocalTime.of(17, 30,8);
        Duration workHours = Duration.between(start, end);
        System.out.println("\nWork Duration: " + workHours.toHours() + " hours " + (workHours.toMinutesPart()) + " minutes " + workHours.toSecondsPart()+" Sec ");
    }
}
