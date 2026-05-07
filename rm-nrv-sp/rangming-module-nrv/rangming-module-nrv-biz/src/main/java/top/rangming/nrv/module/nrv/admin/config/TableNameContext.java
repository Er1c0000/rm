package top.rangming.nrv.module.nrv.admin.config;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TableNameContext {

    private static final ThreadLocal<String> suffixHolder = new ThreadLocal<>();

    public static void setSuffixByTime(Long timestamp) {
        if (timestamp != null && timestamp > 0) {
            String suffix = new SimpleDateFormat("yyyy_MM").format(new Date(timestamp * 1000));
            suffixHolder.set(suffix);
        }
    }

    public static void setSuffixHolder(String suffix) {
        suffixHolder.set(suffix);
    }

    // 获取当前线程的表后缀
    public static String getSuffix() {
        return suffixHolder.get();
    }

    // 清理，防止内存泄漏
    public static void clear() {
        suffixHolder.remove();
    }
}
