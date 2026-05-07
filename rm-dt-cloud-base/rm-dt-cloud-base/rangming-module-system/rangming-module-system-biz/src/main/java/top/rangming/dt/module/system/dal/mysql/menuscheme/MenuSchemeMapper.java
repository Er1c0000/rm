package top.rangming.dt.module.system.dal.mysql.menuscheme;

import org.apache.ibatis.annotations.Mapper;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.dt.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.dt.module.system.controller.admin.menuscheme.vo.MenuSchemePageReqVO;
import top.rangming.dt.module.system.dal.dataobject.menuscheme.MenuSchemeDO;

/**
 * 菜单方案 Mapper
 *
 * @author adminRm01
 */
@Mapper
public interface MenuSchemeMapper extends BaseMapperX<MenuSchemeDO> {

    default PageResult<MenuSchemeDO> selectPage(MenuSchemePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MenuSchemeDO>()
                .likeIfPresent(MenuSchemeDO::getSchemeName, reqVO.getSchemeName())
                .eqIfPresent(MenuSchemeDO::getTenantPackageId, reqVO.getTenantPackageId())
                .orderByDesc(MenuSchemeDO::getId));
    }

}