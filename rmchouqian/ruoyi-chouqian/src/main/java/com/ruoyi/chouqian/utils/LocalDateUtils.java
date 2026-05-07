package com.ruoyi.chouqian.utils;


import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class LocalDateUtils {
    public static int getDaysBetween(Date pastDate) {
        long days = ChronoUnit.DAYS.between(
                pastDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate(),
                LocalDate.now()
        );

        if (days > Integer.MAX_VALUE) {
            throw new ArithmeticException("Days overflow: " + days);
        }
        if (days < Integer.MIN_VALUE) {
            throw new ArithmeticException("Days underflow: " + days);
        }

        return (int) days;
    }
}
