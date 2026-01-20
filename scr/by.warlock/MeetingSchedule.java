package by.warlock;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;

public class MeetingSchedule {
    public static void main(String[] args) {
        LocalDate startDate = LocalDate.of(2050, Month.MARCH, 20);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy - EE");
        System.out.println("Начальная дата: " + startDate.format(formatter));

        LocalDate nextThursday = findNearestThursdayFrom(startDate);
        System.out.println("Ближайший четверг: " + nextThursday.format(formatter));

        LocalDate endOfEvents = startDate
                .plusMonths(1)
                .plusWeeks(2);

        System.out.println("Дата окончания встреч: " + endOfEvents.format(formatter));

        LocalDate nextMeetingAt = nextThursday;
        while (nextMeetingAt.isBefore(endOfEvents)) {
            System.out.println("Встреча: " + nextMeetingAt.format(formatter));
            nextMeetingAt = nextMeetingAt.plusWeeks(1);
        }

    }

    private static LocalDate findNearestThursdayFrom(LocalDate date) {
        LocalDate nextDate = date;
        while(!(nextDate.getDayOfWeek().equals(DayOfWeek.THURSDAY))) {
            nextDate = nextDate.plusDays(1);
        }
        return nextDate;
    }
}
