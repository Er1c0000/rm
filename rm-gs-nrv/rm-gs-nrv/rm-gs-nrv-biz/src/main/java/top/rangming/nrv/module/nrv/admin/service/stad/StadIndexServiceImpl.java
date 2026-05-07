package top.rangming.nrv.module.nrv.admin.service.stad;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import top.rangming.nrv.module.nrv.admin.dal.mysql.stad.StadOrderPayMapper;
import top.rangming.nrv.module.nrv.executor.utils.ops.DateUtils;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
@Slf4j
public class StadIndexServiceImpl implements StadIndexService {
    @Resource
    private StadOrderPayMapper stadOrderPayMapper;

    /**
     * 获取起点热力图
     * @param date
     * @param dateType
     * @return
     */
    @Override
    public List<Map<String, Object>> getDepHeatMap(String date, String dateType) {
        // dateType 0：使用date参数指定的日期范围，1:当日，2：昨日，3：前天
        String queryDate = null;
        String startDate = null;
        String endDate = null;

        // 规范化输入：去掉空白，并把 "undefined"/"null" 视为无效
        if (date != null) {
            date = date.trim();
            if (date.isEmpty() || "undefined".equalsIgnoreCase(date) || "null".equalsIgnoreCase(date)) {
                date = null;
            }
        }

        List<Map<String, Object>> rawData = new ArrayList<>();

        if ("1".equals(dateType)) {
            // 当日
            LocalDate targetDate = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
            queryDate = targetDate.format(formatter);
            rawData = stadOrderPayMapper.selectDepartureByDate(queryDate);
        } else if ("2".equals(dateType)) {
            // 昨日
            LocalDate targetDate = LocalDate.now().minusDays(1);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
            queryDate = targetDate.format(formatter);
            rawData = stadOrderPayMapper.selectDepartureByDate(queryDate);
        } else if ("3".equals(dateType)) {
            // 前天
            LocalDate targetDate = LocalDate.now().minusDays(2);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
            queryDate = targetDate.format(formatter);
            rawData = stadOrderPayMapper.selectDepartureByDate(queryDate);
        } else if ("0".equals(dateType)) {
            // dateType为0，使用传入的date参数作为日期范围
            if (date != null && !date.isEmpty() && date.contains(",")) {
                String[] dates = date.split(",");
                if (dates.length == 2) {
                    startDate = formatDateToyyyyMMdd(dates[0].trim());
                    endDate = formatDateToyyyyMMdd(dates[1].trim());
                    log.info("查询出发地数据，日期范围：{} 至 {}", startDate, endDate);
                    rawData = stadOrderPayMapper.selectDepartureByDateRange(startDate, endDate);
                }
            } else {
                // 如果date为空或格式不正确，则默认使用当日
                LocalDate targetDate = LocalDate.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
                queryDate = targetDate.format(formatter);
                rawData = stadOrderPayMapper.selectDepartureByDate(queryDate);
            }
        } else {
            // 其他情况，默认使用当日
            LocalDate targetDate = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
            queryDate = targetDate.format(formatter);
            rawData = stadOrderPayMapper.selectDepartureByDate(queryDate);
        }

        return rawData;
    }

    @Override
    public List<Map<String, Object>> getDestHeatMap(String date, String dateType) {
        // dateType 0：使用date参数指定的日期范围，1:当日，2：昨日，3：前天
        String queryDate = null;
        String startDate = null;
        String endDate = null;

        // 规范化输入：去掉空白，并把 "undefined"/"null" 视为无效
        if (date != null) {
            date = date.trim();
            if (date.isEmpty() || "undefined".equalsIgnoreCase(date) || "null".equalsIgnoreCase(date)) {
                date = null;
            }
        }

        List<Map<String, Object>> rawData = new ArrayList<>();

        if ("1".equals(dateType)) {
            // 当日
            LocalDate targetDate = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
            queryDate = targetDate.format(formatter);
            rawData = stadOrderPayMapper.selectDestinationByDate(queryDate);
        } else if ("2".equals(dateType)) {
            // 昨日
            LocalDate targetDate = LocalDate.now().minusDays(1);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
            queryDate = targetDate.format(formatter);
            rawData = stadOrderPayMapper.selectDestinationByDate(queryDate);
        } else if ("3".equals(dateType)) {
            // 前天
            LocalDate targetDate = LocalDate.now().minusDays(2);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
            queryDate = targetDate.format(formatter);
            rawData = stadOrderPayMapper.selectDestinationByDate(queryDate);
        } else if ("0".equals(dateType)) {
            // dateType为0，使用传入的date参数作为日期范围
            if (date != null && !date.isEmpty() && date.contains(",")) {
                String[] dates = date.split(",");
                if (dates.length == 2) {
                    startDate = formatDateToyyyyMMdd(dates[0].trim());
                    endDate = formatDateToyyyyMMdd(dates[1].trim());
                    log.info("查询目的地数据，日期范围：{} 至 {}", startDate, endDate);
                    rawData = stadOrderPayMapper.selectDestinationByDateRange(startDate, endDate);
                }
            } else {
                // 如果date为空或格式不正确，则默认使用当日
                LocalDate targetDate = LocalDate.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
                queryDate = targetDate.format(formatter);
                rawData = stadOrderPayMapper.selectDestinationByDate(queryDate);
            }
        } else {
            // 其他情况，默认使用当日
            LocalDate targetDate = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
            queryDate = targetDate.format(formatter);
            rawData = stadOrderPayMapper.selectDestinationByDate(queryDate);
        }

/*        // 转换为Map格式返回
        Map<String, Integer> result = new HashMap<>();
        for (Map<String, Object> item : rawData) {
            String location = (String) item.get("location");
            Object countObj = item.get("count");
            int count = 0;

            if (countObj instanceof Number) {
                count = ((Number) countObj).intValue();
            } else {
                count = Integer.parseInt(countObj.toString());
            }

            result.put(location, count);
        }*/

        return rawData;
    }


    /**
     * 将日期字符串从格式 "yyyy-MM-dd HH:mm:ss" 转换为 "yyyyMMdd"
     * @param dateTimeStr 日期时间字符串
     * @return 格式化后的日期字符串
     */
    private String formatDateToyyyyMMdd(String dateTimeStr) {
        try {
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyyMMddHHmmss");
            Date date = inputFormat.parse(dateTimeStr);
            return outputFormat.format(date);
        } catch (Exception e) {
            log.warn("日期格式转换失败: {}, 使用默认当日", dateTimeStr);
            return LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        }
    }

}
