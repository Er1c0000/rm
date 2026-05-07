package top.rangming.nrv.module.system.dal.mysql.permission;

import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.system.controller.admin.permission.vo.menu.MenuVersionSimpleRespVO;
import top.rangming.nrv.module.system.dal.dataobject.permission.MenuVersionDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MenuVersionMapper extends BaseMapperX<MenuVersionDO> {

    List<MenuVersionSimpleRespVO> selectListByTenantId(Long tenantId);
}
