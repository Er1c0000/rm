package top.rangming.dt.module.dt.controller.admin.databoard.dto;

import lombok.Data;

import java.util.List;

/**
 * 数据看板前端dt调用dt后端传递的DTO
 *
 * @author rena
 */
@Data
public class BoardRequestDTO {
    private int flag;
    private String start;
    private String end;
    private List<Long> ids;
    private List<Long> district;
}

