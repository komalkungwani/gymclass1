package gymcom.example.Helpers;

import java.time.LocalDateTime;

public class ClassValidator 
{
    public static boolean isValidClassSchedule(LocalDateTime starthour, LocalDateTime endhour) {
        int startHourValue = starthour.getHour();
        int endHourValue = endhour.getHour();
        return startHourValue >= 0 && startHourValue < 24 && endhour.isAfter(starthour) && endHourValue <= 24;
    }
}