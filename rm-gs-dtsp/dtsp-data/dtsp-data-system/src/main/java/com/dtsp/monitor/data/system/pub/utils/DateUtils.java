package com.dtsp.monitor.data.system.pub.utils;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.xml.bind.DatatypeConverter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

/**
 * @author guoganbiao
 * @Description: 日期时间工具类
 * @date 2014年10月13日 下午1:07:20
 */
public class DateUtils {

    private static final Logger LOG = LoggerFactory.getLogger(DateUtils.class);

    /**
     * 格式：yyyy-MM-dd HH:mm:ss
     */
    public static final String DEFAULT_FORMAT = "yyyy-MM-dd HH:mm:ss";
    /**
     * 格式：yyyyMMdd
     */
    public static final String SHORT_FORMAT = "yyyyMMdd";

    /**
     * 格式：yyyy
     */
    public static final String SHORT_FORMAT_YEAR = "yyyy";
    /**
     * 格式：yyyy-MM-dd
     */
    public static final String SHORT_FORMAT_EX = "yyyy-MM-dd";
    /**
     * 格式：yyyyMMddHH
     */
    public static final String SHORT_FORMAT_HOUR = "yyyyMMddHH";
    /**
     * 格式：yyyyMM
     */
    public static final String SHORT_FORMAT_MONTH = "yyyyMM";
    /**
     * 格式：yyyyMMddHHmmssS
     */
    public static final String LONG_FORMAT = "yyyyMMddHHmmssS";
    /**
     * 格式：yyyyMMddHHmmss
     */
    public static final String FORMAT_YMDHMS = "yyyyMMddHHmmss";
    /**
     * 格式：yyyyMMddHHmm
     */
    public static final String FORMAT_YMDHM = "yyyyMMddHHmm";
    /**
     * 格式：yyyy-MM-dd HH:mm
     */
    public static final String DEFAULT_FORMAT_WX = "yyyy-MM-dd HH:mm";
    /**
     * 格式：MM-dd HH:mm
     */
    public static final String FORMAT_MDHM = "MM-dd HH:mm";

    public static String format(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat(DEFAULT_FORMAT);
        return sdf.format(date);
    }

    public static String format(long time) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(DEFAULT_FORMAT);
            return sdf.format(new Long(time));
        } catch (Exception e) {
            LOG.error("error : {}", time);
        }
        return null;
    }


    /**
     * 得到当前日期字符串 格式（yyyy-MM-dd） pattern可以为："yyyy-MM-dd" "HH:mm:ss" "E"
     */
    public static String getDate(String pattern) {
        return DateFormatUtils.format(new Date(), pattern);
    }

    /**
     * @param iso8601Time ：2014-10-12T20:41:17+08:00
     * @return Date
     * @throws
     * @author QXX
     * @date 2014年10月13日 上午11:54:05
     * @Description: 字符串格式转换为Date类型
     */
    public static Date iso8601TimeStr2Date(String iso8601Time) {
        try {
            return DatatypeConverter.parseDateTime(iso8601Time).getTime();
        } catch (IllegalArgumentException e) {
            LOG.error("iso8601TimeStr2Date error : {}", iso8601Time);
        }
        return null;
    }

    /**
     * @param dateStr yyyyMMddHHmmss
     * @return Date
     * @throws
     * @author QXX
     * @date 2014年10月13日 下午1:16:17
     * @Description: 时间字符串转换为Date对象
     */
    public static Date yyyyMMddHHmmss2Date(String dateStr) {
        if (StringUtils.isNotBlank(dateStr)) {
            SimpleDateFormat sdf = new SimpleDateFormat(FORMAT_YMDHMS);
            try {
                return sdf.parse(dateStr);
            } catch (ParseException e) {
                LOG.error("yyyyMMddHHmmss2Date error:{}", dateStr);
            }
        }
        return null;
    }

    /**
     * @param date   日期时间
     * @param format 格式化格式
     * @return
     * @throws
     * @author QXX
     * @date 2014年10月13日 下午2:32:36
     * @Description: 日期时间格式化
     */
    public static String format(Date date, String format) {
        if (date == null) {
            return null;
        }
        if (format == null) {
            return format(date);
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat(format);
        return dateFormat.format(date);
    }

    public static String format(String time, String format) {
        if (time == null) {
            return null;
        }
        if (format == null) {
            return null;
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat(format);
        return dateFormat.format(new Long(time));
    }

    /**
     * @param source 时间字符串 yyyy-MM-dd HH:mm:ss
     * @return
     * @throws
     * @author QXX
     * @date 2014年10月14日 下午2:11:59
     * @Description: 默认格式化格式为yyyy-MM-dd HH:mm:ss的字符串
     */
    public static Date parse(String source) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(DEFAULT_FORMAT);
            return sdf.parse(source);
        } catch (Exception ex) {
            LOG.error("Date parse exception. source: {}", source);
        }
        return null;
    }

    /**
     * @param source 时间字符串
     * @param format 时间字符串格式
     * @return
     * @throws
     * @author QXX
     * @date 2014年10月14日 下午2:10:11
     * @Description: 时间字符串格式话
     */
    public static Date parse(String source, String format) {
        SimpleDateFormat dateFormat = new SimpleDateFormat(format);
        try {
            Date date = dateFormat.parse(source);
            return date;
        } catch (ParseException ex) {
            LOG.error("Date parse exception. source: {}, format: {}", source, format, ex);
        }
        return null;
    }

    /**
     * @param source  原日期时间字符串
     * @param format  原日期时间字符串的格式
     * @param desform 目标日期时间字符串的格式
     * @return 日期时间字符串
     * @throws
     * @author QXX
     * @date 2014年10月14日 下午2:13:17
     * @Description: 日期时间字符串 格式转换
     */
    public static String format(String source, String format, String desform) {
        Date date = parse(source, format);
        if (date == null) {
            return null;
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat(desform);
        return dateFormat.format(date);
    }

    public static Date getPreMonth(Date date) {
        return getPreMonthByNumber(date, 1);
    }

    public static Date getPreMonthByNumber(Date date, int number) {
        if (date == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        int month = calendar.get(Calendar.MONTH);
        calendar.set(Calendar.MONTH, month - number);
        return calendar.getTime();
    }

    public static Date getAfterMonthByNumber(Date date, int number) {
        if (date == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        int month = calendar.get(Calendar.MONTH);
        calendar.set(Calendar.MONTH, month + number);
        return calendar.getTime();
    }

    public static Date getNextMonthByNumber(Date date, int number) {
        return getPreMonthByNumber(date, -number);
    }

    public static Date getPreDaysDate(Date date, int number) {
        if (date == null) {
            return null;
        }
        long predaysTime = date.getTime() - 1000L * number * 24L * 3600L;
        return new Date(predaysTime);
    }

    public static Date getPreDayDate(Date date) {
        return getPreDaysDate(date, 1);
    }

    public static Date getNextDaysDate(Date date, int number) {
        return getPreDaysDate(date, -number);
    }

    public static String getLastDayOfMonth(int year, int month) {
        Calendar calendar = GregorianCalendar.getInstance(Locale.CHINESE);
        calendar.set(year, month, 1);

        Date date = new Date(calendar.getTimeInMillis() - 86400000L);
        return format(date, "yyyy年M月dd日");
    }

    public static long getDValue2Day(Date start, Date end) {
        long dValue = 0;
        try {
            long l = end.getTime() - start.getTime();
            dValue = l / (24 * 60 * 60 * 1000);
        } catch (Exception e) {
            LOG.error("getDValue2Day: {}", e);
        }
        return dValue;
    }

    /**
     * 例如：得到12日19:43的上一小时12日18:43
     */
    public static long getPreviousHour(Date time, int num) {
        long result = 0;
        try {
            Calendar cal = Calendar.getInstance();
            // 日历为今天
            cal.setTime(time);
            long tm;
            long tm1;
            // 得到当前时间与1970年1月1日0点相距的毫秒数
            tm = cal.getTimeInMillis();
            // 得到前一小时与1970年1月1日0点相距的毫秒数
            tm1 = tm - num * 60 * 60 * 1000;
            Date time1 = new Date(tm1);
            SimpleDateFormat sdf = new SimpleDateFormat(SHORT_FORMAT_HOUR);
            // tm就是前一小时的日期的字符串表示
            result = Long.valueOf(sdf.format(time1));
        } catch (Exception e) {
            LOG.error("getPreviousHour: {}", e);
        }
        return result;
    }

    /**
     * 获得 seconds 后的时间
     *
     * @param date    - 指定时间
     * @param seconds - 多少秒后，可以是负数
     * @return seconds 后的时间
     */
    public static Date getNextSeconds(Date date, int seconds) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.SECOND, seconds);
        return cal.getTime();
    }

    /**
     * 例如：得到12日19:43的上一分钟
     */
    public static long getPreviousMinute(Date time, int num) {
        long result = 0;
        try {
            Calendar cal = Calendar.getInstance();
            // 日历为今天
            cal.setTime(time);
            long tm;
            long tm1;
            // 得到当前时间与1970年1月1日0点相距的毫秒数
            tm = cal.getTimeInMillis();
            // 得到前一分钟与1970年1月1日0点相距的毫秒数
            tm1 = tm - num * 60 * 1000;
            Date time1 = new Date(tm1);
            result = time1.getTime();
        } catch (Exception e) {
            LOG.error("getPreviousMinute: {}", e);
        }
        return result;
    }

    public static long getNextHour(Date time, int num) {
        return getPreviousHour(time, -num);
    }

    /**
     * cc like "14/Nov/2013:00:00:01";
     *
     * @param cc
     * @return
     */
    public static String getDateTime(String cc, String format) {
        String result = StringUtils.EMPTY;
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MMM/yyyy:HH:mm:ss", new Locale("English"));
        try {
            if (StringUtils.isBlank(cc)) {
                return result;
            }
            cc = cc.replaceAll("\\[", StringUtils.EMPTY);
            Date date = sdf.parse(cc);
            SimpleDateFormat dateformat = new SimpleDateFormat(format);
            result = dateformat.format(date);
        } catch (Exception e) {
            LOG.error("getDateTime: {}", e);
        }
        return result;
    }

    public static long getDifference(String date1, String date2, String format) {
        long l1 = 0L;
        try {
            SimpleDateFormat df = new SimpleDateFormat(format);
            Date now = df.parse(date1);
            Date date = df.parse(date2);
            l1 = now.getTime() - date.getTime();
        } catch (Exception e) {
            LOG.error("getDifference: {}", e);
        }
        return l1;
    }

    public static long getSecond(String source, String format) {
        long second = 0L;
        try {
            Date tempDate = parse(source, format);
            if (Objects.nonNull(tempDate)) {
                second = tempDate.getTime() / 1000L;
            }
        } catch (Exception e) {
            LOG.error("getSecond: {}", e);
        }
        return second;
    }

    /**
     * @return
     * @throws
     * @author QXX
     * @date 2014年10月12日 下午3:16:26
     * @Description: 获取当前月份的最大数
     */
    public static int getCurrentMonthDays() {
        Calendar a = Calendar.getInstance();
        // 把日期设置为当月第一天
        a.set(Calendar.DATE, 1);
        // 日期回滚一天，也就是最后一天
        a.roll(Calendar.DATE, -1);
        int maxDate = a.get(Calendar.DATE);
        return maxDate;
    }

    /**
     * 转换为时间（天,时:分:秒.毫秒）
     *
     * @param timeMillis
     * @return
     */
    public static String formatDateTime(long timeMillis) {
        long day = timeMillis / (24 * 60 * 60 * 1000);
        long hour = (timeMillis / (60 * 60 * 1000) - day * 24);
        long min = ((timeMillis / (60 * 1000)) - day * 24 * 60 - hour * 60);
        long s = (timeMillis / 1000 - day * 24 * 60 * 60 - hour * 60 * 60 - min * 60);
        long sss = (timeMillis - day * 24 * 60 * 60 * 1000 - hour * 60 * 60 * 1000 - min * 60 * 1000 - s * 1000);
        return (day > 0 ? day + "," : "") + hour + ":" + min + ":" + s + "." + sss;
    }

    /**
     * 转换为时间（天,时:分:秒.毫秒）
     *
     * @param timeMins
     * @timeMin
     */
    public static String convertDateTime(Long timeMins,Integer gap) {
        if (Objects.isNull(timeMins)) {
            timeMins = 0L;
        }
        long hour = timeMins / gap;
        long min = timeMins % gap;
        /*long day = timeMins / (24 * 60);
        long hour = (timeMins / (60) - day * 24);
        long min = (timeMins - day * 24 * 60 - hour * 60);*/
        return hour + "学时" + min + "分";
    }

    /**
     * 返回指定日期是全年的第几周
     *
     * @param date
     * @return
     */
    public static int getWeek(Date date) {
        int week = -1;
        try {
            Calendar cl = Calendar.getInstance();
            cl.setTime(date);
            week = cl.get(Calendar.WEEK_OF_YEAR);
        } catch (Exception e) {
            LOG.error("getWeek: {}", e);
        }
        return week;
    }

    /**
     * 返回指定日期是全年的月份
     *
     * @param date
     * @return
     */
    public static int getYearMonth(Date date) {
        int month = -1;
        int limitMonthLength = 10;
        try {
            Calendar cl = Calendar.getInstance();
            cl.setTime(date);
            month = cl.get(Calendar.MONTH) + 1;
            if (month < limitMonthLength) {
                month = Integer.valueOf(String.valueOf(cl.get(Calendar.YEAR)) + 0 + month);
            } else {
                month = Integer.valueOf(String.valueOf(cl.get(Calendar.YEAR)) + month);
            }
        } catch (Exception e) {
            LOG.error("getYearMonth: {}", e);
        }
        return month;
    }


    /**
     * @param date
     * @return YEAR 年
     * @throws
     * @author QXX
     * @date 2014年10月12日 下午3:25:02
     * @Description: 根据时间获取当前的年份
     */
    public static int getYear(Date date) {
        Calendar cl = Calendar.getInstance();
        cl.setTime(date);
        return cl.get(Calendar.YEAR);
    }

    /**
     * @param date
     * @return MONTH 月
     * @throws
     * @author QXX
     * @date 2014年10月12日 下午3:23:38
     * @Description: 根据时间获取当前的月份数
     */
    public static int getMonth(Date date) {
        Calendar cl = Calendar.getInstance();
        cl.setTime(date);
        return cl.get(Calendar.MONTH) + 1;

    }

    /**
     * @param date
     * @return DAY_OF_MONTH 日
     * @throws
     * @author QXX
     * @date 2014年10月12日 下午3:27:27
     * @Description: 获取日期
     */
    public static int getDayOfMonth(Date date) {
        Calendar cl = Calendar.getInstance();
        cl.setTime(date);
        return cl.get(Calendar.DAY_OF_MONTH);

    }

    /**
     * @return String yyyyMMdd
     * @throws
     * @author QXX
     * @date 2014年10月21日 上午11:47:13
     * @Description: 获取昨天的日期
     */
    public static String getYesterdayDate(String format) {
        Date yesterday = DateUtils.getPreDayDate(new Date());
        return DateUtils.format(yesterday, format);
    }

    /**
     * @param format
     * @return
     * @author LCQ
     * @date 2014年12月2日  下午3:21:13
     * @description: 获取前i天的日期
     */
    public static String getPreDayDate(String format, int i) {
        Date preDayDate = getPreDaysDate(new Date(), i);
        return DateUtils.format(preDayDate, format);
    }


    public static List<String> getDateArray(Date date1, Date date2) {
        Calendar startCalendar = Calendar.getInstance();
        Calendar endCalendar = Calendar.getInstance();
        SimpleDateFormat df = new SimpleDateFormat("M.dd");
        startCalendar.setTime(date1);
        endCalendar.setTime(date2);
        List<String> list = new ArrayList<>();
        while (true) {
            startCalendar.add(Calendar.DAY_OF_MONTH, 1);
            if (startCalendar.getTimeInMillis() <= endCalendar.getTimeInMillis()) {
                list.add(df.format(startCalendar.getTime()));
            } else {
                break;
            }
        }
        return list;
    }

    /**
     * <p>Title: parseAllowNull</p>
     *
     * @param source 时间字符串 yyyy-MM-dd HH:mm:ss 或  空字符串
     * @return
     * @Description: 默认格式化格式为yyyy-MM-dd HH:mm:ss的字符串
     * @author zyq
     * @date 2017-08-03 下午2:34:07
     */
    public static Date parseAllowNull(String source) {
        Date date = null;
        try {
            if (StringUtils.isNotBlank(source)) {
                SimpleDateFormat sdf = new SimpleDateFormat(DEFAULT_FORMAT);
                date = sdf.parse(source);
            }
            return date;
        } catch (Exception ex) {
            LOG.error("Date parse exception. source: {}", source);
        }
        return null;
    }

    /**
     * <p>Title: minuteToMillisecond</p>
     * <p>Description: 分钟转毫秒</p>
     *
     * @param minute
     * @return
     * @author zyq
     * @date 2017-08-08 下午6:56:18
     */
    public static int minuteToMillisecond(int minute) {
        return minute * 60 * 1000;
    }

    /**
     * 计算两个时间段月份的时长.
     *
     * @param startMonth
     * @param endMonth
     * @return
     */
    public static int getDiffNumOfMonth(Date startMonth, Date endMonth) {
        // 兼容测试环境数据总是会NULL. add on 2019/08/06 for abtest.
        if (startMonth == null || endMonth == null) {
            return 0;
        }
        int monthNum = 0;
        int yearNum = 0;
        Calendar startCalendar = Calendar.getInstance();
        Calendar endCalendar = Calendar.getInstance();
        startCalendar.setTime(startMonth);
        endCalendar.setTime(endMonth);
        yearNum = endCalendar.get(Calendar.YEAR) - startCalendar.get(Calendar.YEAR);
        monthNum = endCalendar.get(Calendar.MONTH) - startCalendar.get(Calendar.MONTH);
        return yearNum * 12 + monthNum;
    }

    /**
     * 不满30天算一个月
     *
     * @param startMonth
     * @param endMonth
     * @return
     */
    public static int getDiffNumOfMonth30(Date startMonth, Date endMonth) {
        long day = getDValue2Day(startMonth, endMonth) + 1;
        if (day % 30 == 0) {
            return (int) day / 30;
        } else {
            return (int) day / 30 + 1;
        }
    }

    public static int getCurrentAndValueDate(String startDate, String endDate) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");
        try {
            String date = startDate.replace("年", "").replace("月", "");
            Date d1 = sdf.parse(date);
            Date d2 = sdf.parse(endDate);
            return getDiffNumOfMonth(d1, d2);
        } catch (Exception e) {
            LOG.error("getCurrentAndValueDate: {}", e);
        }
        return 0;
    }

    /**
     * 日期相减
     *
     * @param date  java.util.Date类型日期
     * @param date1 日期
     * @return 返回相减后的日期
     */
    public static int diffMin(Date date, Date date1) {
        return (int) ((getMillis(date) - getMillis(date1)) / (1000 * 60));
    }


    /**
     * 返回毫秒
     *
     * @param date java.util.Date类型日期
     * @return 返回毫秒
     */
    public static long getMillis(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        return c.getTimeInMillis();
    }

    public static int calMon(int days) {
        if (days % 30 == 0) {
            return days / 30;
        } else {
            return days / 30 + 1;
        }
    }

    /**
     * 返回最小时间
     *
     * @param dates
     * @return
     */
    public static Date min(Date... dates) {
        Date minDate = null;
        if (null != dates && dates.length > 0) {
            int len = dates.length;
            for (int i = 0; i < len; i++) {
                if (dates[i] == null) {
                    continue;
                }
                if (null == minDate) {
                    minDate = dates[i];
                }
                if (minDate.after(dates[i])) {
                    minDate = dates[i];
                }
            }
        }
        return minDate;
    }


    public static boolean isAfterTime(Date destinationTime) {
        //当前时间大于目标时间
        return new Date().after(destinationTime);
    }

    public static boolean beginGreeterThanEnd(Date beginTime, Date endTime) {
        //开始时间大于目标时间
        return beginTime.after(endTime);
    }

    public static Date localDateTimeToDate(LocalDateTime localDateTime) {
        if (Objects.isNull(localDateTime)) {
            return null;
        }
        Instant instant = localDateTime.atZone(ZoneId.systemDefault()).toInstant();
        return Date.from(instant);
    }

    public static Date localDate2Date(LocalDate localDate) {
        if (null == localDate) {
            return null;
        }
        ZonedDateTime zonedDateTime = localDate.atStartOfDay(ZoneId.systemDefault());
        return Date.from(zonedDateTime.toInstant());
    }

    /**
     * 获取当前时间距离第二天凌晨的秒数.
     *
     * @return .
     */
    public static Long getSecondsNextEarlyMorning() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, 1);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return (cal.getTimeInMillis() - System.currentTimeMillis()) / 1000;
    }

    /**
     * 描述:获取上lastMonth个月的第一天.
     *
     * @return
     */
    public static String getLastMinMonthDate(int lastMonth, String format) {
        SimpleDateFormat dft = new SimpleDateFormat(format);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(Calendar.MONTH, -lastMonth);
        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMinimum(Calendar.DAY_OF_MONTH));
        return dft.format(calendar.getTime());
    }

    /***
     * 日期减一天、加一天
     *
     * @param offset
     *            日期偏移量，正数是加，反之亦然
     * @param _date
     *            2014-11-24
     * @return 减一天：2014-11-23或(加一天：2014-11-25)
     */
    public static String dateOffset(int offset, Date _date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        Calendar cl = Calendar.getInstance();
        Date date = null;
        cl.setTime(_date);
        cl.add(Calendar.DAY_OF_MONTH, offset);
        date = cl.getTime();
        return sdf.format(date);
    }

    /***
     * autor:chenyufeng
     * 日期减一天、加一天
     *
     * @param offset
     *            日期偏移量，正数是加，反之亦然
     * @param _date
     *            2014-11-24
     * @return 减一天：2014-11-23或(加一天：2014-11-25)
     */
    public static String dateOffsetTwo(int offset, Date _date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
        Calendar cl = Calendar.getInstance();
        Date date = null;
        cl.setTime(_date);
        cl.add(Calendar.DAY_OF_MONTH, offset);
        date = cl.getTime();
        return sdf.format(date);
    }

    /**
     * 返回两个时刻的月份相减,不精确到日期（不考虑时刻先后)
     *
     * @param from
     * @param to
     * @return
     */
    public static int monthDiff(LocalDateTime from, LocalDateTime to) {
        if (from == null || to == null) {
            return 0;
        }
        return Math.abs((to.getYear() - from.getYear()) * 12 + to.getMonthValue() - from.getMonthValue());
    }

    /**
     * 返回两个日期的月份相减,不精确到日期（不考虑日期先后)
     *
     * @param from
     * @param to
     * @return
     */
    public static int monthDiff(LocalDate from, LocalDate to) {
        if (from == null || to == null) {
            return 0;
        }
        return Math.abs((to.getYear() - from.getYear()) * 12 + to.getMonthValue() - from.getMonthValue());
    }

    /**
     * 日转换为字符串
     *
     * @param day
     * @return
     */
    public static String getDayStr(Integer day) {
        if (day.compareTo(10) < 0) {
            //如果小于10，前面拼接上0
            return "0" + day;
        }
        return String.valueOf(day);
    }

    public static long getExamValidtime(String startTime, String endTime, String format) {
        LocalDateTime start = LocalDateTime.parse(startTime, DateTimeFormatter.ofPattern(format));
        LocalDateTime end = LocalDateTime.parse(endTime, DateTimeFormatter.ofPattern(format));
        long minutes = ChronoUnit.MINUTES.between(start, end);
        return minutes;
    }
}
