package top.rangming.nrv.framework.excel.core.util;

import top.rangming.nrv.framework.common.util.http.HttpUtils;
import top.rangming.nrv.framework.excel.core.handler.SelectSheetWriteHandler;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.converters.longconverter.LongStringConverter;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import lombok.Cleanup;
import lombok.SneakyThrows;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Excel 工具类
 *
 * @author 芋道源码
 */
public class ExcelUtils {

    /**
     * 将列表以 Excel 响应给前端
     *
     * @param response  响应
     * @param filename  文件名
     * @param sheetName Excel sheet 名
     * @param head      Excel head 头
     * @param data      数据列表哦
     * @param <T>       泛型，保证 head 和 data 类型的一致性
     * @throws IOException 写入失败的情况
     */
    public static <T> void write(HttpServletResponse response, String filename, String sheetName,
                                 Class<T> head, List<T> data) throws IOException {
        // 输出 Excel
        EasyExcel.write(response.getOutputStream(), head)
                .autoCloseStream(false) // 不要自动关闭，交给 Servlet 自己处理
                .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy()) // 基于 column 长度，自动适配。最大 255 宽度
                .registerWriteHandler(new SelectSheetWriteHandler(head)) // 基于固定 sheet 实现下拉框
                .registerConverter(new LongStringConverter()) // 避免 Long 类型丢失精度
                .sheet(sheetName).doWrite(data);
        // 设置 header 和 contentType。写在最后的原因是，避免报错时，响应 contentType 已经被修改了
        response.addHeader("Content-Disposition", "attachment;filename=" + HttpUtils.encodeUtf8(filename));
        response.setContentType("application/vnd.ms-excel;charset=UTF-8");
    }

    public static <T> List<T> read(MultipartFile file, Class<T> head) throws IOException {
        @Cleanup InputStream inputStream = file.getInputStream();
        return EasyExcel.read(inputStream, head, null)
                .autoCloseStream(false)  // 不要自动关闭，交给 Servlet 自己处理
                .doReadAllSync();
//        // 过滤掉全为null或全字段为空的行
//        return list.stream()
//                .filter(ExcelUtils::notAllFieldsEmpty)
//                .collect(Collectors.toList());
    }
    /**
     * 判断对象所有字段是否都为null或空字符串
     */
    private static boolean notAllFieldsEmpty(Object obj) {
        if (obj == null) return false;
        for (java.lang.reflect.Field field : obj.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            try {
                Object value = field.get(obj);
                if (value != null && !(value instanceof String && ((String) value).trim().isEmpty())) {
                    return true; // 只要有一个字段不为null/空，就不是空行
                }
            } catch (IllegalAccessException ignored) {}
        }
        return false;
    }


    public static <T> List<T> readExtra(MultipartFile file, Class<T> head) throws IOException {
        List<T> resultList = new ArrayList<>();

        InputStream inputStream = file.getInputStream();

        // 获取注解字段名集合（ExcelProperty 中配置的表头字段）
        Set<String> knownFields = Arrays.stream(head.getDeclaredFields())
                .filter(f -> f.isAnnotationPresent(ExcelProperty.class))
                .flatMap(f -> {
                    ExcelProperty annotation = f.getAnnotation(ExcelProperty.class);
                    String[] values = annotation.value();
                    return Arrays.stream(values.length > 0 ? values : new String[]{f.getName()});
                })
                .collect(Collectors.toSet());

        List<String> headers = new ArrayList<>();

        EasyExcel.read(inputStream, new AnalysisEventListener<Map<Integer, String>>() {
            @Override
            public void invokeHeadMap(Map<Integer, String> headMap, AnalysisContext context) {
                headMap.values().stream().filter(Objects::nonNull).forEach(headers::add);
            }

            @Override
            public void invoke(Map<Integer, String> data, AnalysisContext context) {
                try {
                    T instance = head.getDeclaredConstructor().newInstance();
                    Map<String, String> extra = new LinkedHashMap<>();

                    for (int i = 0; i < headers.size(); i++) {
                        String colName = headers.get(i);
                        String cellValue = data.get(i);

                        // 判断当前字段是否属于实体类字段
                        boolean isKnownField = knownFields.contains(colName);

                        if (isKnownField) {
                            // 设置到对应字段
                            for (Field field : head.getDeclaredFields()) {
                                ExcelProperty prop = field.getAnnotation(ExcelProperty.class);
                                if (prop != null && Arrays.asList(prop.value()).contains(colName)) {
                                    field.setAccessible(true);
                                    field.set(instance, cellValue); // 如果需要类型转换，这里需要处理
                                    break;
                                }
                            }
                        } else {
                            // 放入 extra 字段
                            extra.put(colName, cellValue);
                        }
                    }

                    // 设置 extra 字段（假设实体类中有一个字段名为 "extra"，类型为 Map<String, String>）
                    Field extraField = head.getDeclaredField("extra");
                    extraField.setAccessible(true);
                    extraField.set(instance, extra);

                    resultList.add(instance);
                } catch (Exception e) {
                    throw new RuntimeException("Excel行数据解析失败", e);
                }
            }

            @Override
            public void doAfterAllAnalysed(AnalysisContext context) {
            }
        }).sheet().doRead();

        return resultList;
    }

    public static <T> List<T> readExtra(InputStream inputStream, Class<T> head, int rowIndex) throws IOException {
        List<T> resultList = new ArrayList<>();

        // 获取注解字段名集合（ExcelProperty 中配置的表头字段）
        Set<String> knownFields = Arrays.stream(head.getDeclaredFields())
                .filter(f -> f.isAnnotationPresent(ExcelProperty.class))
                .flatMap(f -> {
                    ExcelProperty annotation = f.getAnnotation(ExcelProperty.class);
                    String[] values = annotation.value();
                    return Arrays.stream(values.length > 0 ? values : new String[]{f.getName()});
                })
                .collect(Collectors.toSet());

        List<String> headers = new ArrayList<>();

        EasyExcel.read(inputStream, new AnalysisEventListener<Map<Integer, String>>() {
            int currentRow = 0;
            @Override
            public void invoke(Map<Integer, String> data, AnalysisContext context) {
                try {
                    if(currentRow < rowIndex) {
                        currentRow++;
                        return;
                    }
                    else if (currentRow == rowIndex) {
                        data.values().stream().filter(Objects::nonNull).forEach(headers::add);
                        currentRow++;
                        return;
                    }

                    T instance = head.getDeclaredConstructor().newInstance();
                    Map<String, String> extra = new LinkedHashMap<>();

                    for (int i = 0; i < headers.size(); i++) {
                        String colName = headers.get(i);
                        String cellValue = data.get(i);

                        // 判断当前字段是否属于实体类字段
                        boolean isKnownField = knownFields.contains(colName);

                        if (isKnownField) {
                            // 设置到对应字段
                            for (Field field : head.getDeclaredFields()) {
                                ExcelProperty prop = field.getAnnotation(ExcelProperty.class);
                                if (prop != null && Arrays.asList(prop.value()).contains(colName)) {
                                    field.setAccessible(true);
                                    field.set(instance, cellValue); // 如果需要类型转换，这里需要处理
                                    break;
                                }
                            }
                        } else {
                            // 放入 extra 字段
                            extra.put(colName, cellValue);
                        }
                    }

                    // 设置 extra 字段（假设实体类中有一个字段名为 "extra"，类型为 Map<String, String>）
                    Field extraField = head.getDeclaredField("extra");
                    extraField.setAccessible(true);
                    extraField.set(instance, extra);

                    resultList.add(instance);
                } catch (Exception e) {
                    throw new RuntimeException("Excel行数据解析失败", e);
                }
            }

            @Override
            public void doAfterAllAnalysed(AnalysisContext context) {
            }
        }).sheet().headRowNumber(0).doRead();
        return resultList;
    }

    public static List<String> readExcelRow(InputStream inputStream, int targetRowIndex) {
        List<String> result = new ArrayList<>();
        try {
            EasyExcel.read(inputStream)
                    .headRowNumber(0) // 没有表头，整行是数据
                    .registerReadListener(new AnalysisEventListener<LinkedHashMap<Integer, String>>() {
                        int currentRow = 0;
                        @Override
                        public void invoke(LinkedHashMap<Integer, String> data, AnalysisContext context) {
                            if (currentRow == targetRowIndex) {
                                result.addAll(data.values()); // 按列顺序取值
                                throw new RuntimeException();
                            }
                            currentRow++;
                        }
                        @Override
                        public void doAfterAllAnalysed(AnalysisContext context) {}
                    })
                    .sheet()
                    .doReadSync();
        } catch (RuntimeException e) {
            // 只是接收中断RuntimeException
        }
        return result;
    }

}
