package top.rangming.dt.dt174.service.security;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import top.rangming.dt.dt174.controller.admin.security.vo.SecurityPageReqVO;
import top.rangming.dt.dt174.controller.admin.security.vo.SecuritySaveReqVO;
import top.rangming.dt.dt174.dal.dataobject.security.SecurityDO;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.util.object.BeanUtils;

import top.rangming.dt.dt174.dal.mysql.security.SecurityMapper;

import static top.rangming.dt.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.dt.dt174.enums.ErrorCodeConstants.*;

/**
 * 安全员 Service 实现类
 *
 * @author KB
 */
@Service
@Validated
public class SecurityServiceImpl implements SecurityService {

    @Resource
    private SecurityMapper securityMapper;

    @Override
    public Integer createSecurity(SecuritySaveReqVO createReqVO) {
        // 插入
        SecurityDO security = BeanUtils.toBean(createReqVO, SecurityDO.class);
        securityMapper.insert(security);
        // 返回
        return security.getId();
    }

    @Override
    public void updateSecurity(SecuritySaveReqVO updateReqVO) {
        // 校验存在
        validateSecurityExists(updateReqVO.getId());
        // 更新
        SecurityDO updateObj = BeanUtils.toBean(updateReqVO, SecurityDO.class);
        securityMapper.updateById(updateObj);
    }

    @Override
    @Transactional
    public void deleteSecurity(Integer id) {
        // 校验存在
        validateSecurityExists(id);
        // 删除
        if(securityMapper.deleteById(id)>0){
            securityMapper.setDeleteTime(id, LocalDateTime.now());
        };

    }

    private void validateSecurityExists(Integer id) {
        if (securityMapper.selectById(id) == null) {
            throw exception(SECURITY_NOT_EXISTS);
        }
    }

    @Override
    public SecurityDO getSecurity(Integer id) {
        return securityMapper.selectById(id);
    }

    @Override
    public PageResult<SecurityDO> getSecurityPage(SecurityPageReqVO pageReqVO) {
        return securityMapper.selectPage(pageReqVO);
    }

}