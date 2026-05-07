package com.dtsp.monitor.socket.core.annotation;


import cn.hutool.core.util.CharsetUtil;

import java.lang.annotation.*;

/**
* @ProjectName:
* @Description: TODO    定义属性的字节长度
* @Author: mlx99
* @Date: 2022/3/30 17:29
* @version v1.0
*/
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface FieldLength {
    /**
    * 字节长度
    */
    int len();

    /***
     * 值类型
     * @return
     */
    Class getCls() default String.class;

    /**
     * 编码
     */
    String chartset() default CharsetUtil.GBK;

    /**
     * 属性值为空是否处理到报文数据域：true-处理，false-忽略
     */
    boolean isNull() default true;

    /**
     * 日期格式化
     */
    String dateFormat() default "yyyyMMddHHmmss";

    /***
     * 是否转换为BCD码
     * @return
     */
    boolean isBcd() default false;

}
