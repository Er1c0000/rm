package top.rangming.nrv.module.system.dal.dataobject.customcategory;

import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 系统自定义分类 DO
 *
 * @author 陈厚来
 */

@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomcategoryAndValueDO extends BaseDO{
    private Long id;                 // 值ID (v.id)
    private Long categoryId;         // 分类ID (c.id)
    private String categoryName;     // 分类名称 (c.name)
    private String label;            // 值标签 (v.label)
    private Integer status;          // 状态 (v.status)
}