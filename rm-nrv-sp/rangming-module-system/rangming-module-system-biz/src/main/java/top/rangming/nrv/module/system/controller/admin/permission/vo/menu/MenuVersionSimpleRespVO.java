package top.rangming.nrv.module.system.controller.admin.permission.vo.menu;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MenuVersionSimpleRespVO {

    private Long id;

    private String versionName;

    private LocalDateTime createTime;
}
