package top.rangming.dt.module.system.service.menuscheme;

import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.module.system.controller.admin.menuscheme.vo.MenuSchemePageReqVO;
import top.rangming.dt.module.system.controller.admin.menuscheme.vo.MenuSchemeSaveReqVO;
import top.rangming.dt.module.system.dal.dataobject.menuscheme.MenuSchemeDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 菜单方案 Service 接口
 *
 * @author adminRm01
 */
public interface MenuSchemeService {

    /**
     * 创建菜单方案
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createMenuScheme(@Valid MenuSchemeSaveReqVO createReqVO);

    /**
     * 更新菜单方案
     *
     * @param updateReqVO 更新信息
     */
    void updateMenuScheme(@Valid MenuSchemeSaveReqVO updateReqVO);

    /**
     * 删除菜单方案
     *
     * @param id 编号
     */
    void deleteMenuScheme(Long id);

    /**
     * 获得菜单方案
     *
     * @param id 编号
     * @return 菜单方案
     */
    MenuSchemeDO getMenuScheme(Long id);

    /**
     * 获得菜单方案分页
     *
     * @param pageReqVO 分页查询
     * @return 菜单方案分页
     */
    PageResult<MenuSchemeDO> getMenuSchemePage(MenuSchemePageReqVO pageReqVO);

    List<MenuSchemeDO> getMenuSchemeByPackageId(Long packageId);
}