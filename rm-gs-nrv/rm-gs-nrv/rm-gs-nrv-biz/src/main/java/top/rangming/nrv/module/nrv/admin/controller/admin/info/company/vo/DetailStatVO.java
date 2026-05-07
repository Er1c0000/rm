package top.rangming.nrv.module.nrv.admin.controller.admin.info.company.vo;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 网约车平台公司营运规模信息 VO
 *
 * @author rena
 */
@Data
public class DetailStatVO {

    /**
     * 规模ID
     */
    @TableId
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 平台注册网约车数量
     */
    private Integer vehicleNum;
    /**
     * 平台注册驾驶员数量
     */
    private Integer driverNum;

}