package com.dtsp.monitor.server.web.tocc.request;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @Description TODO    tocc数据获取参数
 * @Author mlx99
 * @Date 2024/12/23 下午3:28
 * @Version 1.0
 */
@Data
public class ToccDataRequest {
    /**
     * 接口获取的数据类型
     * school   驾培培训机构
     * coach    驾培教练
     * region   驾培电子围栏
     * car      驾培车辆
     * student  驾培学员
     * teachImg 培训过程照片
     */
    @NotNull(message = "数据类型不能为空")
    private String dataType;

    /**
     * 起始时间
     */
    @NotNull(message = "起始时间不能为空")
    private String startTime;
    /**
     * 结束时间
     */
    @NotNull(message = "结束时间不能为空")
    private String endTime;
    //分页参数
    /**
     * 当前页码
     */
    private Integer current = 1;
    /**
     * 每页数量
     */
    private Integer size = 100;

    public LocalDateTime getStartTime() {
        LocalDateTime startTime = LocalDateTime.parse(this.startTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        return startTime;
    }

    public LocalDateTime getEndTime() {
        LocalDateTime endTime = LocalDateTime.parse(this.endTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        return endTime;
    }

    public Integer getCurrent() {
        if(this.current < 1){
            return 1;
        }
        return current;
    }


    public Integer getSize() {
        if(this.size > 500){
            return 500;
        }
        return size;
    }

}
