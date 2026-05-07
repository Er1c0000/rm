package top.rangming.gs.system.service.permission;

import top.rangming.gs.framework.tenant.core.aop.TenantIgnore;
import top.rangming.gs.framework.web.core.util.WebFrameworkUtils;
import top.rangming.gs.system.controller.admin.permission.vo.menu.MenuVersionSimpleRespVO;
import top.rangming.gs.system.dal.dataobject.permission.MenuDO;
import top.rangming.gs.system.dal.dataobject.permission.MenuVersionDO;
import top.rangming.gs.system.dal.dataobject.permission.SystemTenantMenu;
import top.rangming.gs.system.dal.mysql.permission.MenuVersionMapper;
import top.rangming.gs.system.service.tenant.TenantMenuService;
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
    private TenantMenuService tenantMenuService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @TenantIgnore
    public void saveMenuVersion(String versionName, Long tenantId) {
        List<SystemTenantMenu> systemTenantMenus = tenantMenuService.getTenantMenuByTenantId(tenantId);
        MenuVersionDO menuVersionDO = new MenuVersionDO().setVersionName(versionName)
                .setMenu(systemTenantMenus)
                .setTenantId(tenantId)
                .setCreator(WebFrameworkUtils.getLoginUserId())
                .setCreateTime(LocalDateTime.now());
        menuVersionMapper.insert(menuVersionDO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @TenantIgnore
    public List<MenuVersionSimpleRespVO> selectListByTenantId(Long tenantId) {
        return menuVersionMapper.selectListByTenantId(tenantId);
    }

    @Override
    @TenantIgnore
    public List<MenuDO> selectMenuByVersion(Long versionId) {
        MenuVersionDO menuVersionDO = menuVersionMapper.selectById(versionId);
        List<MenuDO> menuDOS = menuVersionDO.getMenu().stream()
                .map(tenantMenuService::convertToMenuDO)
                .collect(Collectors.toList());
        return menuDOS;
    }

    @Override
    @TenantIgnore
    @Transactional(rollbackFor = Exception.class)
    public void rollbackMenuByVersion(Long versionId) {
        MenuVersionDO menuVersionDO = menuVersionMapper.selectById(versionId);
        tenantMenuService.deleteByTenantId(menuVersionDO.getTenantId());
        tenantMenuService.saveBatch(menuVersionDO.getMenu());
        menuVersionMapper.delete(
                new LambdaQueryWrapper<MenuVersionDO>()
                        .gt(MenuVersionDO::getCreateTime, menuVersionDO.getCreateTime())
        );
    }

    @Override
    @TenantIgnore
    public void deleteByTenantId(Long tenantId) {
        menuVersionMapper.delete(
                new LambdaQueryWrapper<MenuVersionDO>()
                        .eq(MenuVersionDO::getTenantId, tenantId)
        );
    }
}
