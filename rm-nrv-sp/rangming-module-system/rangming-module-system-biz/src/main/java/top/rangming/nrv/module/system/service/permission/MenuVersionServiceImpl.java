package top.rangming.nrv.module.system.service.permission;

import cn.hutool.core.date.LocalDateTimeUtil;
import top.rangming.nrv.framework.common.util.date.LocalDateTimeUtils;
import top.rangming.nrv.framework.env.core.context.EnvContextHolder;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;
import top.rangming.nrv.framework.web.core.util.WebFrameworkUtils;
import top.rangming.nrv.module.system.controller.admin.permission.vo.menu.MenuVersionSimpleRespVO;
import top.rangming.nrv.module.system.dal.dataobject.permission.MenuDO;
import top.rangming.nrv.module.system.dal.dataobject.permission.MenuVersionDO;
import top.rangming.nrv.module.system.dal.dataobject.permission.SystemTenantMenu;
import top.rangming.nrv.module.system.dal.mysql.permission.MenuVersionMapper;
import top.rangming.nrv.module.system.service.tenant.TenantMenuService;
import top.rangming.nrv.module.system.service.tenant.TenantService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Date;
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
