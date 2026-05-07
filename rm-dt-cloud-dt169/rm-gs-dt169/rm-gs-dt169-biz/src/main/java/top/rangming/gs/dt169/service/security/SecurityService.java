package top.rangming.gs.dt169.service.security;

import javax.validation.*;
import top.rangming.gs.dt169.controller.admin.security.vo.SecurityPageReqVO;
import top.rangming.gs.dt169.controller.admin.security.vo.SecuritySaveReqVO;
import top.rangming.gs.dt169.dal.dataobject.security.SecurityDO;
import top.rangming.gs.framework.common.pojo.PageResult;

/**
 * 安全员 Service 接口
 *
 * @author KB
 */
public interface SecurityService {

    /**
     * 创建安全员
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createSecurity(@Valid SecuritySaveReqVO createReqVO);

    /**
     * 更新安全员
     *
     * @param updateReqVO 更新信息
     */
    void updateSecurity(@Valid SecuritySaveReqVO updateReqVO);

    /**
     * 删除安全员
     *
     * @param id 编号
     */
    void deleteSecurity(Integer id);

    /**
     * 获得安全员
     *
     * @param id 编号
     * @return 安全员
     */
    SecurityDO getSecurity(Integer id);

    /**
     * 获得安全员分页
     *
     * @param pageReqVO 分页查询
     * @return 安全员分页
     */
    PageResult<SecurityDO> getSecurityPage(SecurityPageReqVO pageReqVO);

}