package top.rangming.nrv.module.system.service.permission;

import top.rangming.nrv.module.system.controller.admin.permission.vo.menu.MenuVersionSimpleRespVO;
import top.rangming.nrv.module.system.dal.dataobject.permission.MenuDO;
import top.rangming.nrv.module.system.dal.dataobject.permission.MenuVersionDO;
import top.rangming.nrv.module.system.dal.dataobject.permission.SystemTenantMenu;

import java.util.List;

public interface MenuVersionService {

    void saveMenuVersion(String versionName, Long tenantId);

    List<MenuVersionSimpleRespVO> selectListByTenantId(Long tenantId);

    List<MenuDO> selectMenuByVersion(Long versionId);

    void rollbackMenuByVersion(Long versionId);

    void deleteByTenantId(Long id);
}
