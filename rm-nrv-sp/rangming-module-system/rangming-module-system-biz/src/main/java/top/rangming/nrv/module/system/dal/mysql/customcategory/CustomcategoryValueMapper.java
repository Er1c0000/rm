package top.rangming.nrv.module.system.dal.mysql.customcategory;

import java.util.*;

import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.system.dal.dataobject.customcategory.CustomcategoryValueDO;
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