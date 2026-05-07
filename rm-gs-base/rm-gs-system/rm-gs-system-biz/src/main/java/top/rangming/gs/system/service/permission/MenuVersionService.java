package top.rangming.gs.system.service.permission;

import top.rangming.gs.system.controller.admin.permission.vo.menu.MenuVersionSimpleRespVO;
import top.rangming.gs.system.dal.dataobject.permission.MenuDO;

import java.util.List;

public interface MenuVersionService {

    void saveMenuVersion(String versionName, Long tenantId);

    List<MenuVersionSimpleRespVO> selectListByTenantId(Long tenantId);

    List<MenuDO> selectMenuByVersion(Long versionId);

    void rollbackMenuByVersion(Long versionId);

    void deleteByTenantId(Long id);
}
