package com.dtsp.monitor.server.web.common.valid;

import javax.validation.Payload;

/**
 * 枚举值校验
 * @author linjie
 */
public @interface EnumValid {
    // 错误信息
    String message() default "{非法的枚举值}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    // 枚举类
    Class<? extends Enum<?>> enumClass();

    // 枚举校验方法
    String enumMethod() default "isValidEnum";

    // 是否允许为空
    boolean allowNull() default false;
}
