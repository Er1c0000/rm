package top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

import java.time.LocalDateTime;

/**
 * 网约车平台公司服务机构 DO
 *
 * @author rena
 */
@TableName("base_info_company_service")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class DetailServiceDO{

    /**
     * 服务ID
     */
    @TableId
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 行政区划代码
     */
    private Integer address;
    /**
     * 服务机构名称
     */
    private String serviceName;
    /**
     * 服务机构代码
     */
    private String serviceNo;
    /**
     * 服务机构地址
     */
    private String detailAddress;
    /**
     * 负责人姓名
     */
    private String responsibleName;
    /**
     * 负责人联系电话
     */
    private String responsiblePhone;
    /**
     * 服务机构管理者姓名
     */
    private String managerName;
    /**
     * 管理人联系电话
     */
    private String managerPhone;
    /**
     * 服务机构紧急联系电话
     */
    private String contactPhone;
    /**
     * 行政文书送达邮寄地址
     */
    private String mailAddress;
    /**
     * 服务机构设立日期
     */
    private Long createDate;
    /**
     * 状态（0：有效，1：无效）
     */
    private Integer state;
    /**
     * 操作标识（1：新增，2：更新，3：删除）
     */
    private Integer flag;
    /**
     * 保留字段
     */
    private String reserved;
    /**
     * 数据库插入时间
     */
    private LocalDateTime insertTime;
    /**
     * 数据库更新时间
     */
    private LocalDateTime modifyTime;

}