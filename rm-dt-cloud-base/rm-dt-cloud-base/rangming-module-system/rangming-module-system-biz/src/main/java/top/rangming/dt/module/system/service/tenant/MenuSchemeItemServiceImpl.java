package top.rangming.dt.module.system.service.tenant;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.springframework.stereotype.Service;
import top.rangming.dt.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.dt.framework.tenant.core.aop.TenantIgnore;
import top.rangming.dt.module.system.dal.dataobject.permission.MenuDO;
import top.rangming.dt.module.system.dal.dataobject.permission.MenuSchemeItem;
import top.rangming.dt.module.system.dal.mysql.permission.MenuSchemeItemMapper;
import top.rangming.dt.module.system.service.permission.MenuService;
import top.rangming.dt.module.system.service.permission.MenuVersionService;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

@Service
public class MenuSchemeItemServiceImpl implements MenuSchemeItemService {

    @Resource
    private MenuService menuService;
    @Resource
    private MenuSchemeItemMapper menuSchemeItemMapper;
    @Resource
    private MenuVersionService menuVersionService;

    @Override
    @TenantIgnore
    public void saveBatch(Long menuSchemeId, Set<Long> menuIds) {
        if (menuIds == null || menuIds.isEmpty()) {
            return;
        }

        // 1. 查询菜单信息（假设你有一个 menuMapper.selectBatchIds）
        List<MenuDO> menus = menuService.getMenuList(menuIds);
        if (menus.isEmpty()) {
            return;
        }

        // 2. 构造 SystemTenantMenu 列表
        List<MenuSchemeItem> insertList = new ArrayList<>();
        for (MenuDO menu : menus) {
            MenuSchemeItem item = convertToMenuSchemeItem(menu);
            item.setMenuSchemeId(menuSchemeId);
            insertList.add(item);
        }

        // 3. 批量插入
        insertList.forEach(m -> menuSchemeItemMapper.insert(m));
        menuVersionService.saveMenuVersion("默认配置", menuSchemeId);
    }

    @Override
    @TenantIgnore
    public void deleteByMenuSchemeId(Long menuSchemeId) {
        menuSchemeItemMapper.delete(new LambdaQueryWrapper<MenuSchemeItem>()
                .eq(MenuSchemeItem::getMenuSchemeId, menuSchemeId));
    }

    @Override
    @TenantIgnore
    public List<MenuDO> getByMenuSchemeId(Long menuSchemeId) {
        List<MenuDO> list = menuService.getMenuList();
        list = menuService.filterDisableMenus(list);
        return menuService.filterMenus(list, null, menuSchemeId);
    }

    @Override
    @TenantIgnore
    public void updateBatch(List<MenuSchemeItem> menuSchemeItems) {
        for (MenuSchemeItem menu : menuSchemeItems) {
            LambdaUpdateWrapper<MenuSchemeItem> wrapper = new LambdaUpdateWrapper<>();
            wrapper.eq(MenuSchemeItem::getMenuSchemeId, menu.getMenuSchemeId())
                    .eq(MenuSchemeItem::getMenuId, menu.getMenuId());
            menuSchemeItemMapper.update(menu, wrapper);
        }
    }

    @Override
    @TenantIgnore
    public void deleteBatch(Long menuSchemeId, Set<Long> menuIds) {
        if (menuIds == null || menuIds.isEmpty()) {
            return;
        }
        menuSchemeItemMapper.delete(new LambdaQueryWrapper<MenuSchemeItem>()
                .eq(MenuSchemeItem::getMenuSchemeId, menuSchemeId)
                .in(MenuSchemeItem::getMenuId, menuIds));
    }

    @Override
    @TenantIgnore
    public void saveBatch(List<MenuSchemeItem> menuSchemeItems) {
        menuSchemeItemMapper.insert(menuSchemeItems);
    }

    @Override
    @TenantIgnore
    public List<MenuSchemeItem> getMenuSchemeItemByMenuSchemeId(Long menuSchemeId, Boolean visible) {
        List<MenuSchemeItem> menuSchemeItems = menuSchemeItemMapper.selectList(new LambdaQueryWrapperX<MenuSchemeItem>()
                .eq(MenuSchemeItem::getMenuSchemeId, menuSchemeId)
                .eqIfPresent(MenuSchemeItem::getVisible, visible)
        );
        if(CollUtil.isEmpty(menuSchemeItems)) {
            return Collections.emptyList();
        }
        return menuSchemeItems;
    }
}
