package top.rangming.dt.module.system.service.permission;

import top.rangming.dt.module.system.controller.admin.permission.vo.menu.MenuVersionSimpleRespVO;
import top.rangming.dt.module.system.dal.dataobject.permission.MenuDO;

import java.util.List;

public interface MenuVersionService {

    void saveMenuVersion(String versionName, Long tenantId);

    List<MenuVersionSimpleRespVO> selectListByMenuSchemeId(Long menuSchemeId);

    List<MenuDO> selectMenuByVersion(Long versionId);

    void rollbackMenuByVersion(Long versionId);

    void deleteByMenuSchemeId(Long id);
}
