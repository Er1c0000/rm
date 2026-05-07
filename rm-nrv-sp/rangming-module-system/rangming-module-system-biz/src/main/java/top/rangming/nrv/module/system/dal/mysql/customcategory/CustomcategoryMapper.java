package top.rangming.nrv.module.system.dal.mysql.customcategory;

import java.util.*;

import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.system.dal.dataobject.customcategory.CustomcategoryAndValueDO;
import top.rangming.nrv.module.system.dal.dataobject.customcategory.CustomcategoryDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.system.controller.admin.customcategory.vo.*;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 系统自定义分类 Mapper
 *
 * @author 陈厚来
 */
@Mapper
public interface CustomcategoryMapper extends BaseMapperX<CustomcategoryDO> {

    default PageResult<CustomcategoryDO> selectPage(CustomcategoryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CustomcategoryDO>()
                .eqIfPresent(CustomcategoryDO::getServiceTableId, reqVO.getServiceTableId())
                .likeIfPresent(CustomcategoryDO::getName, reqVO.getName())
                .betweenIfPresent(CustomcategoryDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CustomcategoryDO::getId));
    }


    @Select("SELECT v.id, c.id AS category_id, c.name AS category_name, " +
            "v.label, v.status, v.create_time AS value_create_time " +
            "FROM system_customcategory c " +
            "INNER JOIN system_customcategory_value v ON c.id = v.customcategory_id " +
            "WHERE c.service_table_id = #{serviceTableId} " +
            "AND c.tenant_id = #{tenantId} AND v.tenant_id = #{tenantId} " +
            "AND c.deleted = 0 AND v.deleted = 0 " +
            "ORDER BY c.id, v.id")
    List<CustomcategoryAndValueDO> selectCustomcategoryAndValue(
            @Param("serviceTableId") Long serviceTableId,
            @Param("tenantId") Long tenantId
    );



}