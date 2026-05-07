package com.dtsp.monitor.base.common.config.mybatitsPlus;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.incrementer.IdentifierGenerator;
import com.dtsp.monitor.base.common.annotation.AuthTitleName;
import com.dtsp.monitor.base.common.enums.OrderTitleEnum;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * @version v1.0
 * @ClassName: CustomerIdGenerator
 * @Description: TODO
 * @Author: mlx99
 * @Date: 2022/10/21 12:51
 */
//@Component
public class CustomerIdGenerator implements IdentifierGenerator {
    @Override
    public Long nextId(Object entity) {
        return IdGenerator.generateId();
    }

    @Override
    public String nextUUID(Object entity) {
        long id = IdUtil.getSnowflake().nextId();
        // 填充自己的Id生成器，
        AuthTitleName authTitleName = entity.getClass().getAnnotation(AuthTitleName.class);
        if(null != authTitleName && !OrderTitleEnum.NONE.name().equals(authTitleName.value())){
            return StrUtil.builder().append(authTitleName.value())
                    .append(LocalDate.now().format(DateTimeFormatter.ofPattern("MMdd")))
                    .append(id).toString();
        }else{
            return StrUtil.builder().append(LocalDate.now().format(DateTimeFormatter.ofPattern("yyMMdd")))
                    .append(id).toString();
        }
    }

}
