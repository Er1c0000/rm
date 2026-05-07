package top.rangming.dt.module.system.service.tenant;


import top.rangming.dt.module.system.dal.dataobject.permission.MenuDO;
import top.rangming.dt.module.system.dal.dataobject.permission.MenuSchemeItem;

import java.util.List;
import java.util.Set;

public interface MenuSchemeItemService {


    void saveBatch(Long menuSchemeId, Set<Long> menuIds);

    void deleteByMenuSchemeId(Long menuSchemeId);

    default MenuSchemeItem convertToMenuSchemeItem(MenuDO menuDO) {
        MenuSchemeItem menuSchemeItem = new MenuSchemeItem();
        menuSchemeItem.setMenuName(menuDO.getName());
        menuSchemeItem.setMenuId(menuDO.getId());
        menuSchemeItem.setParentId(menuDO.getParentId());
        menuSchemeItem.setSort(menuDO.getSort());
        menuSchemeItem.setVisible(menuDO.getVisible());
        return menuSchemeItem;
    }

    default MenuDO convertToMenuDO(MenuSchemeItem menuSchemeItem) {
        MenuDO menuDO = new MenuDO();
        menuDO.setId(menuSchemeItem.getMenuId());
        menuDO.setName(menuSchemeItem.getMenuName());
        menuDO.setParentId(menuSchemeItem.getParentId());
        menuDO.setSort(menuSchemeItem.getSort());
        menuDO.setVisible(menuSchemeItem.getVisible());
        return menuDO;
    }

    List<MenuDO> getByMenuSchemeId(Long menuSchemeId);

    void updateBatch(List<MenuSchemeItem> menuSchemeItems);

    void deleteBatch(Long id, Set<Long> menuIds);

    void saveBatch(List<MenuSchemeItem> menuSchemeItems);

    List<MenuSchemeItem> getMenuSchemeItemByMenuSchemeId(Long menuSchemeId, Boolean visible);
}
