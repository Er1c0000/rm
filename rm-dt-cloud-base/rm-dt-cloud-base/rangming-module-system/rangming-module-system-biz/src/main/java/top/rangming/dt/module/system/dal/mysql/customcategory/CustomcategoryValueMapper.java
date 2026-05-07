package top.rangming.dt.module.system.dal.mysql.customcategory;

import java.util.*;

import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.pojo.PageParam;
import top.rangming.dt.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.dt.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.dt.module.system.dal.dataobject.customcategory.CustomcategoryValueDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 系统自定义分类值 Mapper
 *
 * @author 陈厚来
 */
@Mapper
public interface CustomcategoryValueMapper extends BaseMapperX<CustomcategoryValueDO> {

    default PageResult<CustomcategoryValueDO> selectPage(PageParam reqVO, Long customcategoryId) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CustomcategoryValueDO>()
            .eq(CustomcategoryValueDO::getCustomcategoryId, customcategoryId)
            .orderByDesc(CustomcategoryValueDO::getId));
    }

    default int deleteByCustomcategoryId(Long customcategoryId) {
        return delete(CustomcategoryValueDO::getCustomcategoryId, customcategoryId);
    }
}