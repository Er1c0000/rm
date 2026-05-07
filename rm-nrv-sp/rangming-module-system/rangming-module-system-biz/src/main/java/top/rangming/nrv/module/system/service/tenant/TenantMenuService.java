package top.rangming.nrv.module.system.service.tenant;

import top.rangming.nrv.module.system.dal.dataobject.permission.MenuDO;
import top.rangming.nrv.module.system.dal.dataobject.permission.SystemTenantMenu;

import java.util.List;
import java.util.Set;

public interface TenantMenuService {


    void saveBatch(Long tenantId, Set<Long> menuIds);

    void deleteByTenantId(Long tenantId);

    default SystemTenantMenu convertToTenantMenu(MenuDO menuDO) {
        SystemTenantMenu systemTenantMenu = new SystemTenantMenu();
        systemTenantMenu.setMenuName(menuDO.getName());
        systemTenantMenu.setMenuId(menuDO.getId());
        systemTenantMenu.setParentId(menuDO.getParentId());
        systemTenantMenu.setSort(menuDO.getSort());
        systemTenantMenu.setVisible(menuDO.getVisible());
        return systemTenantMenu;
    }

    default MenuDO convertToMenuDO(SystemTenantMenu systemTenantMenu) {
        MenuDO menuDO = new MenuDO();
        menuDO.setId(systemTenantMenu.getMenuId());
        menuDO.setName(systemTenantMenu.getMenuName());
        menuDO.setParentId(systemTenantMenu.getParentId());
        menuDO.setSort(systemTenantMenu.getSort());
        menuDO.setVisible(systemTenantMenu.getVisible());
        return menuDO;
    }

    List<MenuDO> getByTenantId(Long tenantId);

    void updateBatch(List<SystemTenantMenu> systemTenantMenus);

    void deleteBatch(Long id, Set<Long> menuIds);

    void saveBatch(List<SystemTenantMenu> systemTenantMenus);

    List<SystemTenantMenu> getTenantMenuByTenantId(Long tenantId);
}
