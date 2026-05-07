package top.rangming.dt.module.dt.controller.admin.databoard.dto;

import lombok.Data;

import java.util.List;

/**
 * 数据看板dt后端调用jp后端传递的DTO
 *
 * @author rena
 */
@Data
public class DataBoardDTO {
    private String startTime;
    private String endTime;
    private List<Long> esEnterpriseId;

}
