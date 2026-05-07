package top.rangming.nrv.module.nrv.executor.utils.ops;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class DateUtils {
    private static Logger log = LoggerFactory.getLogger(DateUtils.class);
    public static final String DATE_PATTERN_STR = "yyyyMMdd";
    public static final String DATE_PATTERN = "yyyy-MM-dd";
    public static final String DATE_PATTERN_TIME = "yyyy-MM-dd HH:mm:ss";
    private static final SimpleDateFormat sdfDays = new SimpleDateFormat("yyyyMMdd");

    public static String getDateTimeString() {
        DateFormat dfmt = new SimpleDateFormat("yyyyMMddHHmmss");
        return dfmt.format(new Date());
    }

    public static String getDateString() {
        DateFormat dfmt = new SimpleDateFormat("yyyyMMdd");
        return dfmt.format(new Date());
    }

    public static String getYYYYMMDDHH24MISS(String strYYYY_MM_DD) {
        String tmp = "";

        try {
            Date d = getDate(strYYYY_MM_DD, "yyyy-MM-dd");
            DateFormat dfmt = new SimpleDateFormat("yyyyMMddHHmmss");
            return dfmt.format(d);
        } catch (ParseException e) {
            log.warn("", e);
            return tmp;
        }
    }

    public static String getDateString(String pattern) {
        DateFormat dfmt = new SimpleDateFormat(pattern);
        return dfmt.format(new Date());
    }

    public static String getPeriod(String param) {
        String Time = "";
        DateFormat dm = new SimpleDateFormat("yyyy-MM-dd");
        List<String> date = new ArrayList();
        String dateStart = dm.format(new Date()) + " 00:00:00";
        String dateEnd = dm.format(new Date()) + " 59:59:59";
        date.add(dateStart);
        date.add(dateEnd);
        if ("start".equals(param)) {
            Time = (String)date.get(0);
        } else if ("end".equals(param)) {
            Time = (String)date.get(1);
        }

        return Time;
    }

    public static String getDateString(int days, String pattern) {
        DateFormat dfmt = new SimpleDateFormat(pattern);
        long days2 = (long)days;
        return dfmt.format(new Date((new Date()).getTime() + 86400000L * days2));
    }

    public static String getDateString(Date date) {
        if (date == null) {
            return "";
        } else {
            SimpleDateFormat vdfmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            return vdfmt.format(date);
        }
    }

    public static String getShortDateString(Date date) {
        if (date == null) {
            return "";
        } else {
            SimpleDateFormat vdfmt = new SimpleDateFormat("yyyy-MM-dd");
            return vdfmt.format(date);
        }
    }

    public static String getDays() {
        return sdfDays.format(new Date());
    }

    public static String getDateString(Date date, String pattern) {
        SimpleDateFormat sdfmt = new SimpleDateFormat(pattern);
        return date != null ? sdfmt.format(date) : "";
    }

    public static String getDateString(String date, String pattern) {
        if (date != null && !"".equals(date) && !"null".equals(date)) {
            try {
                Date d = new Date(date);
                return getDateString(d, pattern);
            } catch (Exception e) {
                log.warn("", e);
                return "";
            }
        } else {
            return "";
        }
    }

    public static String getDateString(java.sql.Date date, String pattern) {
        SimpleDateFormat sdfmt = new SimpleDateFormat(pattern);
        return date != null ? sdfmt.format(date) : "";
    }

    public static java.sql.Date getSQLDate(String date) {
        SimpleDateFormat s = new SimpleDateFormat("yyyy-MM-dd");

        try {
            if (VerifyObject.verifyString(date)) {
                Date d = s.parse(date);
                return new java.sql.Date(d.getTime());
            } else {
                return null;
            }
        } catch (ParseException e) {
            log.warn("", e);
            return null;
        }
    }

    public static Date parseDate(String strDate) {
        Date date = null;
        DateFormat dfmt = new SimpleDateFormat("yyyy-MM-dd");

        try {
            date = dfmt.parse(strDate);
        } catch (ParseException var4) {
        }

        return date;
    }

    public static Date getDate(String strDate) throws ParseException {
        DateFormat dfmt = new SimpleDateFormat("yyyyMMddHHmmss");
        return dfmt.parse(strDate);
    }

    public static Date getDate_(String strDate) throws ParseException {
        DateFormat dfmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return dfmt.parse(strDate);
    }

    public static Date getDate(String strDate, String pattern) throws ParseException {
        if (StringUtils.isEmpty(strDate)) {
            return null;
        } else {
            DateFormat dfmt = new SimpleDateFormat(pattern);
            return dfmt.parse(strDate);
        }
    }

    public static String getStringDate(String stringdate) {
        if (stringdate == null) {
            return null;
        } else {
            SimpleDateFormat formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
            SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String dateString = "";

            try {
                Date date = formatter1.parse(stringdate);
                dateString = formatter2.format(date);
            } catch (ParseException e) {
                log.warn("", e);
            }

            return dateString;
        }
    }

    public static String getStringDate(String stringdate, String fpattern, String tpattern) {
        if (stringdate == null) {
            return null;
        } else {
            SimpleDateFormat formatter1 = new SimpleDateFormat(fpattern);
            SimpleDateFormat formatter2 = new SimpleDateFormat(tpattern);
            String dateString = "";

            try {
                Date date = formatter1.parse(stringdate.trim());
                dateString = formatter2.format(date);
            } catch (ParseException e) {
                log.warn("", e);
            }

            return dateString;
        }
    }

    public static String getChdate(int month_num) {
        Calendar c1 = Calendar.getInstance();
        String result = "";
        c1.add(2, month_num);
        result = String.valueOf(c1.get(1));
        if (c1.get(2) + 1 >= 10) {
            result = result + String.valueOf(c1.get(2) + 1);
        } else {
            result = result + "0" + (c1.get(2) + 1);
        }

        return result;
    }

    public static int getSysYear() {
        Calendar calendar = new GregorianCalendar();
        int iyear = calendar.get(1);
        return iyear;
    }

    public static int getSysMonth() {
        Calendar calendar = new GregorianCalendar();
        int imonth = calendar.get(2) + 1;
        return imonth;
    }

    public static String getDateOfSp(String sp) {
        String reday = "";
        int y = getSysYear();
        int m = getSysMonth();
        int d = getSysDay();
        reday = y + "" + sp;
        if (m < 10) {
            reday = reday + "0" + m + sp;
        } else {
            reday = reday + m + "" + sp;
        }

        if (d < 10) {
            reday = reday + "0" + d;
        } else {
            reday = reday + d + "";
        }

        return reday;
    }

    public static String getDateOfFirstDay(String sp) {
        String reday = "";
        int y = getSysYear();
        int m = getSysMonth();
        reday = y + "" + sp;
        if (m < 10) {
            reday = reday + "0" + m + sp + "01";
        } else {
            reday = reday + m + "" + sp + "01";
        }

        return reday;
    }

    public static int getSysDay() {
        Calendar calendar = new GregorianCalendar();
        int idate = calendar.get(5);
        return idate;
    }

    public static String getDateString2() {
        String tmp = "";
        tmp = getSysYear() + "    " + getSysMonth() + "    " + getSysDay() + "    ";
        return tmp;
    }

    public static int getTwoMonthNum(String startDate, String endDate) {
        int year1 = Integer.parseInt(startDate.substring(0, 4));
        int year2 = Integer.parseInt(endDate.substring(0, 4));
        int month1 = Integer.parseInt(startDate.substring(4));
        int month2 = Integer.parseInt(endDate.substring(4));
        return Math.abs(year1 - year2) * 12 - (month1 - month2) + 1;
    }

    public static String getNextMonth(String startDate, int i) {
        int start = Integer.parseInt(startDate);
        int next = start + i;
        int year = Integer.parseInt(String.valueOf(next).substring(0, 4));
        int month = Integer.parseInt(String.valueOf(next).substring(4));
        if (month > 12) {
            ++year;
            month -= 12;
        }

        return month < 10 ? year + "0" + month : year + "" + month;
    }

    public static int getDays(String yearMonth) {
        int[] days = new int[]{31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int year = Integer.parseInt(yearMonth.substring(0, 4));
        int month = Integer.parseInt(yearMonth.substring(4)) - 1;
        if (month == 1) {
            if (year % 4 == 0) {
                return year % 100 == 0 ? 28 : 29;
            } else {
                return 28;
            }
        } else {
            return days[month];
        }
    }

    public static int isBetweenDays(String startDay, String endDay) {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
        Date date = new Date();
        String today = formatter.format(date);
        startDay = today.substring(0, 6) + startDay;
        endDay = today.substring(0, 6) + endDay;
        return today.compareTo(startDay) >= 0 && today.compareTo(endDay) <= 0 ? 0 : 1;
    }

    public static boolean isDate(String dateStr, String dateFomrat) {
        boolean tmp = false;

        try {
            Date d = getDate(dateStr, dateFomrat);
            DateFormat dfmt = new SimpleDateFormat(dateFomrat);
            dfmt.format(d);
            tmp = true;
        } catch (ParseException var5) {
            tmp = false;
        }

        return tmp;
    }

    public static boolean isBetweenDays(String startDay, String endDay, String dateFomrat) {
        boolean tmp = false;
        if (isDate(startDay, dateFomrat) && isDate(endDay, dateFomrat)) {
            try {
                if (getDate(startDay, dateFomrat).getTime() > getDate(endDay, dateFomrat).getTime()) {
                    tmp = false;
                } else {
                    tmp = true;
                }
            } catch (ParseException var5) {
            }
        }

        return tmp;
    }

    public static String getYyyyMm(String theDayYyyy_mm_dd) {
        String dayYYYYMMDD = "";
        dayYYYYMMDD = StringUtils.replace(theDayYyyy_mm_dd, "-", "");
        return dayYYYYMMDD.substring(0, 6);
    }

    public static boolean isDateStr(String strDate, String pattern) {
        boolean tmp = true;

        try {
            getDate(strDate, pattern);
        } catch (ParseException var4) {
            tmp = false;
        }

        return tmp;
    }

    public static Date getAfterNDaysDate(Date date, int days) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(6, days);
        return cal.getTime();
    }

    public static long DaysBetweenTwoDate(String firstString, String secondString) throws ParseException {
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date firstDate = df.parse(firstString);
        Date secondDate = df.parse(secondString);
        return (secondDate.getTime() - firstDate.getTime()) / 60000L;
    }

    public static long DaysBetweenTwoDateSecond(String firstString, String secondString) throws ParseException {
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date firstDate = df.parse(firstString);
        Date secondDate = df.parse(secondString);
        return (secondDate.getTime() - firstDate.getTime()) / 1000L;
    }

    public static long daysBetweenTwoDate(Date date1, Date date2) {
        long nDay = (date1.getTime() - date2.getTime()) / 86400000L > 0L ? (date1.getTime() - date2.getTime()) / 86400000L : (date2.getTime() - date1.getTime()) / 86400000L;
        return nDay;
    }

    public static long dateInterval(Date date1, Date date2) {
        return (date1.getTime() - date2.getTime()) / 86400000L;
    }

    public static Date getSysdateByJdbc() {
        String yyyyMMddHHmmss = "";
        if (!yyyyMMddHHmmss.equals("")) {
            DateFormat dfmt = new SimpleDateFormat("yyyyMMddHHmmss");

            try {
                return dfmt.parse(yyyyMMddHHmmss);
            } catch (ParseException e) {
                log.warn("getDayIncrease exception: ", e);
                return null;
            }
        } else {
            return null;
        }
    }

    public static Date addYMD(Date date, int yearNum, int monthNum, int dayNum) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(1, yearNum);
        c.add(2, monthNum);
        c.add(5, dayNum);
        return c.getTime();
    }

    public static Date addMonth(Date date, int monthNum) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(2, monthNum);
        return c.getTime();
    }

    public static String getDayIncrease(String endtime, int n) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        try {
            Date todate = sdf.parse(endtime);
            Calendar gc = Calendar.getInstance();
            gc.setTime(todate);
            gc.add(5, n);
            endtime = sdf.format(gc.getTime());
        } catch (ParseException e) {
            log.warn("getDayIncrease exception: ", e);
        }

        return endtime;
    }

    public static String formatDate(String date) {
        Date dateTime = parseDate(date);
        DateFormat dfmt = new SimpleDateFormat("yyyyMMddHHmmss");
        return dfmt.format(dateTime);
    }

    public static Date addMinute(Date date, Integer minute) {
        if (minute == null) {
            return date;
        } else if (date == null) {
            return null;
        } else {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.add(12, minute);
            return calendar.getTime();
        }
    }

    public static Date addHour(Date date, int hour) {
        if (date == null) {
            return null;
        } else {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.add(10, hour);
            return calendar.getTime();
        }
    }

    public static String getDistanceTime(Date one, Date two) {
        long day = 0L;
        long hour = 0L;
        long min = 0L;
        long sec = 0L;
        long time1 = one.getTime();
        long time2 = two.getTime();
        long diff;
        if (time1 < time2) {
            diff = time2 - time1;
        } else {
            diff = time1 - time2;
        }

        day = diff / 86400000L;
        hour = diff / 3600000L - day * 24L;
        min = diff / 60000L - day * 24L * 60L - hour * 60L;
        sec = diff / 1000L - day * 24L * 60L * 60L - hour * 60L * 60L - min * 60L;
        if (day > 0L) {
            return day + "天" + hour + "小时" + min + "分" + sec + "秒";
        } else if (hour > 0L) {
            return hour + "小时" + min + "分" + sec + "秒";
        } else if (min > 0L) {
            return min + "分" + sec + "秒";
        } else {
            return sec > 0L ? sec + "秒" : null;
        }
    }

    public static String Date2TimeStamp(String dateStr, String format) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(format);
            return String.valueOf(sdf.parse(dateStr).getTime() / 1000L);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String TimeStamp2Date(String timestampString, String formats) {
        if (StringUtils.isEmpty(formats)) {
            formats = "yyyy-MM-dd HH:mm:ss";
        }

        Long timestamp = Long.parseLong(timestampString) * 1000L;
        String date = (new SimpleDateFormat(formats, Locale.CHINA)).format(new Date(timestamp));
        return date;
    }

    public static String stampToDate(String s) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        long lt = new Long(s);
        Date date = new Date(lt);
        String res = simpleDateFormat.format(date);
        return res;
    }

    public static Date getNextDay(Date date, Integer nDay) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, nDay);
        date = calendar.getTime();
        return date;
    }

    public static boolean isRightDateStr(String dateStr, String datePattern) {
        DateFormat dateFormat = new SimpleDateFormat(datePattern);

        try {
            dateFormat.setLenient(false);
            dateFormat.parse(dateStr);
            Date date = dateFormat.parse(dateStr);
            String newDateStr = dateFormat.format(date);
            return dateStr.equals(newDateStr);
        } catch (ParseException var5) {
            return false;
        }
    }

    public static String getTimesmorning() {
        Calendar cal = Calendar.getInstance();
        cal.set(cal.get(1), cal.get(2), cal.get(5), 0, 0, 0);
        Date beginOfDate = cal.getTime();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return formatter.format(beginOfDate);
    }

    public static long convert2long(String date) {
        long converTime = 0L;

        try {
            String format = "yyyy-MM-dd HH:mm:ss";
            SimpleDateFormat sf = new SimpleDateFormat(format);
            converTime = sf.parse(date).getTime();
            return converTime;
        } catch (ParseException e) {
            e.printStackTrace();
            return converTime;
        }
    }

    /** @deprecated */
    @Deprecated
    public static int getMonthDiff(String d1, String d2) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Calendar c = Calendar.getInstance();
            c.setTime(sdf.parse(d1));
            int year1 = c.get(1);
            int month1 = c.get(2);
            c.setTime(sdf.parse(d2));
            int year2 = c.get(1);
            int month2 = c.get(2);
            int result;
            if (year1 == year2) {
                result = month1 - month2;
            } else {
                result = 12 * (year1 - year2) + month1 - month2;
            }

            return result;
        } catch (ParseException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static String getToday(String format) {
        SimpleDateFormat df = new SimpleDateFormat(format);
        return df.format(Calendar.getInstance().getTime());
    }

    public static String getDateToString(Date date) {
        DateFormat dfm = new SimpleDateFormat("yyyyMMdd");
        return dfm.format(date);
    }

    public static Long getDateTo10Long(String datetime) {
        if (!StringUtils.isEmpty(datetime)) {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
            LocalDateTime ldt = LocalDateTime.parse(datetime, dtf);
            return ldt.toEpochSecond(ZoneOffset.of("+8"));
        } else {
            return LocalDateTime.now().toEpochSecond(ZoneOffset.of("+8"));
        }
    }

    public static String strToDateFormat(String date, String dateFormat, String tarFormat) {
        try {
            if (!StringUtils.isEmpty(date)) {
                SimpleDateFormat formatter = new SimpleDateFormat(dateFormat);
                formatter.setLenient(false);
                Date newDate = formatter.parse(date);
                formatter = new SimpleDateFormat(tarFormat);
                return formatter.format(newDate);
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }

        return "";
    }

    public static int TimeLeftYears(Date date) {
        LocalDate ageDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        long years = ChronoUnit.YEARS.between(ageDate, LocalDate.now());
        return (int)Math.abs(years);
    }

    public static int TimeLeftMonths(Date date, Date date1) {
        LocalDate ageDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate ageDate1 = date1.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        long months = ChronoUnit.MONTHS.between(ageDate, ageDate1);
        return (int)Math.abs(months);
    }

    public static int TimeLeftDays(Date date) {
        LocalDate ageDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        long days = ChronoUnit.DAYS.between(LocalDate.now(), ageDate);
        return (int)Math.abs(days);
    }

    public static int TimeLeftDays(Date date, int y, int m, int d, ChronoUnit... u) {
        LocalDate ageDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate now = LocalDate.now();
        LocalDate localDate = now.plusYears((long)y).plusMonths((long)m).plusDays((long)d);
        ZoneId zone = ZoneId.systemDefault();
        Instant instant = localDate.atStartOfDay().atZone(zone).toInstant();
        Date from = Date.from(instant);
        if (from.getTime() > date.getTime()) {
            return 0;
        } else {
            if (u.length > 0) {
                if ("Days".equals(u[0].toString())) {
                    return (int)ChronoUnit.DAYS.between(localDate, ageDate);
                }

                if ("Months".equals(u[0].toString())) {
                    return (int)ChronoUnit.MONTHS.between(localDate, ageDate);
                }

                if ("Years".equals(u[0].toString())) {
                    return (int)ChronoUnit.YEARS.between(localDate, ageDate);
                }
            }

            long days = ChronoUnit.DAYS.between(localDate, ageDate);
            return (int)days;
        }
    }

    public static Date TimeLeftDate(Date date, int y, int m, int d) {
        LocalDate ageDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate localDate = ageDate.plusYears((long)y).plusMonths((long)m).plusDays((long)d);
        ZoneId zone = ZoneId.systemDefault();
        Instant instant = localDate.atStartOfDay().atZone(zone).toInstant();
        return Date.from(instant);
    }

    public static Date localDateTimeToDate(String str) {
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime localDate = LocalDateTime.parse(str, inputFormatter);
        return Date.from(localDate.atZone(ZoneId.systemDefault()).toInstant());
    }

    public static Date localDateTimeToDate(String str, String format) {
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern(format);
        LocalDateTime localDate = LocalDateTime.parse(str, inputFormatter);
        return Date.from(localDate.atZone(ZoneId.systemDefault()).toInstant());
    }

}