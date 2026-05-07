package com.dtsp.monitor.socket.common.framework.commons.transform;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午5:00
 * @Version 1.0
 */
public class Bcd {
    public static final int YEAR = LocalDate.now().getYear();
    public static final int YEAR_RANGE;
    public static final int HUNDRED_YEAR;

    public Bcd() {
    }

    public static String toString(byte[] bcd) {
        return new String(toChars(bcd));
    }

    public static char[] toChars(byte[] bcd) {
        char[] chars = new char[bcd.length * 2];
        int i = 0;

        for(int j = 0; i < bcd.length; ++i) {
            chars[j++] = (char)(48 + (bcd[i] >> 4 & 15));
            chars[j++] = (char)(48 + (bcd[i] & 15));
        }

        return chars;
    }

    public static byte[] from(String str) {
        return from(str.toCharArray());
    }

    public static byte[] from(char[] chars) {
        byte[] bcd = new byte[chars.length / 2];
        int i = 0;

        for(int j = 0; i < bcd.length; ++i) {
            bcd[i] = (byte)(chars[j++] - 48 << 4 | chars[j++] - 48 & 15);
        }

        return bcd;
    }

    public static byte[] from(LocalDateTime dateTime) {
        byte[] bcd = new byte[]{bcd(dateTime.getYear() % 100), bcd(dateTime.getMonthValue()), bcd(dateTime.getDayOfMonth()), bcd(dateTime.getHour()), bcd(dateTime.getMinute()), bcd(dateTime.getSecond())};
        return bcd;
    }

    public static LocalDateTime toDateTime(byte[] bcd) {
        int i = bcd.length - 1;
        int year = HUNDRED_YEAR + num(bcd[i - 5]);
        if (year < YEAR_RANGE) {
            year += 100;
        }

        return LocalDateTime.of(year, num(bcd[i - 4]), num(bcd[i - 3]), num(bcd[i - 2]), num(bcd[i - 1]), num(bcd[i]));
    }

    public static byte[] from(LocalDate date) {
        byte[] bcd = new byte[]{bcd(date.getYear() % 100), bcd(date.getMonthValue()), bcd(date.getDayOfMonth())};
        return bcd;
    }

    public static LocalDate toDate(byte[] bcd) {
        int i = bcd.length - 1;
        int year = HUNDRED_YEAR + num(bcd[i - 2]);
        if (year < YEAR_RANGE) {
            year += 100;
        }

        return LocalDate.of(year, num(bcd[i - 1]), num(bcd[i]));
    }

    public static byte bcd(int num) {
        return (byte)(num / 10 << 4 | num % 10 & 15);
    }

    public static int num(byte bcd) {
        return (bcd >> 4 & 15) * 10 + (bcd & 15);
    }

    public static int indexOf(char[] chars, char pad) {
        int i = 0;

        for(int len = chars.length; i < len && chars[i] == pad; ++i) {
        }

        return i;
    }

    static {
        YEAR_RANGE = YEAR - 30;
        HUNDRED_YEAR = YEAR_RANGE / 100 * 100;
    }
}
