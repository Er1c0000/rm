package top.rangming.dt.module.system.service.permission;

import top.rangming.dt.framework.tenant.core.aop.TenantIgnore;
import top.rangming.dt.framework.web.core.util.WebFrameworkUtils;
import top.rangming.dt.module.system.controller.admin.permission.vo.menu.MenuVersionSimpleRespVO;
import top.rangming.dt.module.system.dal.dataobject.permission.MenuDO;
import top.rangming.dt.module.system.dal.dataobject.permission.MenuSchemeItem;
import top.rangming.dt.module.system.dal.dataobject.permission.MenuVersionDO;
import top.rangming.dt.module.system.dal.mysql.permission.MenuVersionMapper;
import top.rangming.dt.module.system.service.tenant.MenuSchemeItemService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MenuVersionServiceImpl implements MenuVersionService {

    @Resource
    private MenuVersionMapper menuVersionMapper;
    @Resource
    private MenuSchemeItemService menuSchemeItemService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @TenantIgnore
    public void saveMenuVersion(String versionName, Long menuSchemeId) {
        List<MenuSchemeItem> menuSchemeItems = menuSchemeItemService.getMenuSchemeItemByMenuSchemeId(menuSchemeId, null);
        MenuVersionDO menuVersionDO = new MenuVersionDO().setVersionName(versionName)
                .setMenu(menuSchemeItems)
                .setMenuSchemeId(menuSchemeId)
                .setCreator(WebFrameworkUtils.getLoginUserId())
                .setCreateTime(LocalDateTime.now());
        menuVersionMapper.insert(menuVersionDO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @TenantIgnore
    public List<MenuVersionSimpleRespVO> selectListByMenuSchemeId(Long tenantId) {
        return menuVersionMapper.selectListByTenantId(tenantId);
    }

    @Override
    @TenantIgnore
    public List<MenuDO> selectMenuByVersion(Long versionId) {
        MenuVersionDO menuVersionDO = menuVersionMapper.selectById(versionId);
        List<MenuDO> menuDOS = menuVersionDO.getMenu().stream()
                .map(menuSchemeItemService::convertToMenuDO)
                .collect(Collectors.toList());
        return menuDOS;
    }

    @Override
    @TenantIgnore
    @Transactional(rollbackFor = Exception.class)
    public void rollbackMenuByVersion(Long versionId) {
        MenuVersionDO menuVersionDO = menuVersionMapper.selectById(versionId);
        menuSchemeItemService.deleteByMenuSchemeId(menuVersionDO.getMenuSchemeId());
        menuSchemeItemService.saveBatch(menuVersionDO.getMenu());
        menuVersionMapper.delete(
                new LambdaQueryWrapper<MenuVersionDO>()
                        .gt(MenuVersionDO::getCreateTime, menuVersionDO.getCreateTime())
        );
    }

    @Override
    @TenantIgnore
    public void deleteByMenuSchemeId(Long tenantId) {
        menuVersionMapper.delete(
                new LambdaQueryWrapper<MenuVersionDO>()
                        .eq(MenuVersionDO::getMenuSchemeId, tenantId)
        );
    }
}
