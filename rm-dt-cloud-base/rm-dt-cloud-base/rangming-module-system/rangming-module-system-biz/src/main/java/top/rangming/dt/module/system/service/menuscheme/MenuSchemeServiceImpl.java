package top.rangming.dt.module.system.service.menuscheme;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.util.object.BeanUtils;
import top.rangming.dt.module.system.controller.admin.menuscheme.vo.MenuSchemePageReqVO;
import top.rangming.dt.module.system.controller.admin.menuscheme.vo.MenuSchemeSaveReqVO;
import top.rangming.dt.module.system.dal.dataobject.menuscheme.MenuSchemeDO;
import top.rangming.dt.module.system.dal.dataobject.tenant.TenantPackageDO;
import top.rangming.dt.module.system.dal.mysql.menuscheme.MenuSchemeMapper;
import top.rangming.dt.module.system.service.permission.MenuVersionService;
import top.rangming.dt.module.system.service.tenant.MenuSchemeItemService;
import top.rangming.dt.module.system.service.tenant.TenantPackageService;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static top.rangming.dt.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.dt.module.system.enums.ErrorCodeConstants.MENU_SCHEME_NOT_EXISTS;

/**
 * 菜单方案 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class MenuSchemeServiceImpl implements MenuSchemeService {

    @Resource
    private MenuSchemeMapper menuSchemeMapper;
    @Resource
    private MenuSchemeItemService menuSchemeItemService;
    @Resource
    private TenantPackageService tenantPackageService;
    @Resource
    private MenuVersionService menuVersionService;

    @Override
    public Long createMenuScheme(MenuSchemeSaveReqVO createReqVO) {
        // 插入
        MenuSchemeDO menuScheme = BeanUtils.toBean(createReqVO, MenuSchemeDO.class);
        menuSchemeMapper.insert(menuScheme);

        // 配置租户时需要将套餐信息转存到system_tenant_menu中
        TenantPackageDO tenantPackage = tenantPackageService.getTenantPackage(menuScheme.getTenantPackageId());
        Set<Long> menuIds = tenantPackage.getMenuIds();
        menuSchemeItemService.saveBatch(menuScheme.getId(), menuIds);
        // 返回
        return menuScheme.getId();
    }

    @Override
    @Transactional
    public void updateMenuScheme(MenuSchemeSaveReqVO updateReqVO) {
        // 校验存在
        MenuSchemeDO menuSchemeDO = validateMenuSchemeExists(updateReqVO.getId());
        // 更新
        MenuSchemeDO updateObj = BeanUtils.toBean(updateReqVO, MenuSchemeDO.class);
        menuSchemeMapper.updateById(updateObj);

        if (ObjectUtil.notEqual(menuSchemeDO.getTenantPackageId(), updateReqVO.getTenantPackageId())) {
            // 检查套餐是否需要更新，如果需要更新则需要删除该租户的tenant_menu
            TenantPackageDO tenantPackage = tenantPackageService.getTenantPackage(updateObj.getTenantPackageId());
            menuSchemeItemService.deleteByMenuSchemeId(menuSchemeDO.getId());
            menuVersionService.deleteByMenuSchemeId(menuSchemeDO.getId());
            menuSchemeItemService.saveBatch(menuSchemeDO.getId(), tenantPackage.getMenuIds());
        }
    }

    @Override
    public void deleteMenuScheme(Long id) {
        // 校验存在
        validateMenuSchemeExists(id);
        // 删除
        menuSchemeMapper.deleteById(id);

        // 删除tenant_menu
        menuSchemeItemService.deleteByMenuSchemeId(id);
        // 删除system_menu_version
        menuVersionService.deleteByMenuSchemeId(id);
    }

    private MenuSchemeDO validateMenuSchemeExists(Long id) {
        MenuSchemeDO menuSchemeDO = menuSchemeMapper.selectById(id);
        if (menuSchemeDO == null) {
            throw exception(MENU_SCHEME_NOT_EXISTS);
        }
        return menuSchemeDO;
    }

    @Override
    public MenuSchemeDO getMenuScheme(Long id) {
        return menuSchemeMapper.selectById(id);
    }

    @Override
    public PageResult<MenuSchemeDO> getMenuSchemePage(MenuSchemePageReqVO pageReqVO) {
        return menuSchemeMapper.selectPage(pageReqVO);
    }

    @Override
    public List<MenuSchemeDO> getMenuSchemeByPackageId(Long packageId) {
        List<MenuSchemeDO> menuSchemeDOList = menuSchemeMapper.selectList(
                new LambdaQueryWrapper<MenuSchemeDO>().eq(MenuSchemeDO::getTenantPackageId, packageId)
        );
        if(CollUtil.isEmpty(menuSchemeDOList))
            return Collections.emptyList();
        return menuSchemeDOList;
    }

}