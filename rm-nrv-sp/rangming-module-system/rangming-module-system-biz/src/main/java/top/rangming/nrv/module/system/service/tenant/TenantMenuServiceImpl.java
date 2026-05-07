package top.rangming.nrv.module.system.service.tenant;

import cn.hutool.core.collection.CollUtil;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;
import top.rangming.nrv.module.system.controller.admin.permission.vo.menu.MenuListReqVO;
import top.rangming.nrv.module.system.dal.dataobject.permission.MenuDO;
import top.rangming.nrv.module.system.dal.dataobject.permission.SystemTenantMenu;
import top.rangming.nrv.module.system.dal.mysql.permission.MenuVersionMapper;
import top.rangming.nrv.module.system.dal.mysql.permission.SystemTenantMenuMapper;
import top.rangming.nrv.module.system.service.permission.MenuService;
import top.rangming.nrv.module.system.service.permission.MenuVersionService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TenantMenuServiceImpl implements TenantMenuService {

    @Resource
    private SystemTenantMenuMapper tenantMenuMapper;
    @Resource
    private MenuService menuService;
    @Resource
    private SystemTenantMenuMapper systemTenantMenuMapper;
    @Resource
    private MenuVersionService menuVersionService;

    @Override
    @TenantIgnore
    public void saveBatch(Long tenantId, Set<Long> menuIds) {
        if (menuIds == null || menuIds.isEmpty()) {
            return;
        }

        // 1. 查询菜单信息（假设你有一个 menuMapper.selectBatchIds）
        List<MenuDO> menus = menuService.getMenuList(menuIds);
        if (menus.isEmpty()) {
            return;
        }

        // 2. 构造 SystemTenantMenu 列表
        List<SystemTenantMenu> insertList = new ArrayList<>();
        for (MenuDO menu : menus) {
            SystemTenantMenu item = convertToTenantMenu(menu);
            item.setTenantId(tenantId);
            insertList.add(item);
        }

        // 3. 批量插入
        insertList.forEach(m -> tenantMenuMapper.insert(m));
        menuVersionService.saveMenuVersion("默认配置", tenantId);
    }

    @Override
    @TenantIgnore
    public void deleteByTenantId(Long tenantId) {
        tenantMenuMapper.delete(new LambdaQueryWrapper<SystemTenantMenu>()
                .eq(SystemTenantMenu::getTenantId, tenantId));
    }

    @Override
    @TenantIgnore
    public List<MenuDO> getByTenantId(Long tenantId) {
        List<MenuDO> list = menuService.getMenuListByTenant(new MenuListReqVO());
        list = menuService.filterDisableMenus(list);
        return menuService.filterMenus(list, null, tenantId);
    }

    @Override
    @TenantIgnore
    public void updateBatch(List<SystemTenantMenu> systemTenantMenus) {
        for (SystemTenantMenu menu : systemTenantMenus) {
            LambdaUpdateWrapper<SystemTenantMenu> wrapper = new LambdaUpdateWrapper<>();
            wrapper.eq(SystemTenantMenu::getTenantId, menu.getTenantId())
                    .eq(SystemTenantMenu::getMenuId, menu.getMenuId());
            systemTenantMenuMapper.update(menu, wrapper);
        }
    }

    @Override
    @TenantIgnore
    public void deleteBatch(Long tenantId, Set<Long> menuIds) {
        if (menuIds == null || menuIds.isEmpty()) {
            return;
        }
        tenantMenuMapper.delete(new LambdaQueryWrapper<SystemTenantMenu>()
                .eq(SystemTenantMenu::getTenantId, tenantId)
                .in(SystemTenantMenu::getMenuId, menuIds));
    }

    @Override
    @TenantIgnore
    public void saveBatch(List<SystemTenantMenu> systemTenantMenus) {
        tenantMenuMapper.insert(systemTenantMenus);
    }

    @Override
    @TenantIgnore
    public List<SystemTenantMenu> getTenantMenuByTenantId(Long tenantId) {
        List<SystemTenantMenu> systemTenantMenus = tenantMenuMapper.selectList(new LambdaQueryWrapper<SystemTenantMenu>()
                .eq(SystemTenantMenu::getTenantId, tenantId));
        if(CollUtil.isEmpty(systemTenantMenus)) {
            return Collections.emptyList();
        }
        return systemTenantMenus;
    }
}
