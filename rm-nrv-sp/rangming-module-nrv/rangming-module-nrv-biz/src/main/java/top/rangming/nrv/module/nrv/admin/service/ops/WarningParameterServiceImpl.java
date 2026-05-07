package top.rangming.nrv.module.nrv.admin.service.ops;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.web.bind.annotation.RequestParam;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.ops.WarningParameter;
import top.rangming.nrv.module.nrv.admin.dal.mysql.ops.WarningParameterMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

@Service
public class WarningParameterServiceImpl implements IWarningParameterService {

    @Resource
    private WarningParameterMapper warningParameterMapper;

    @Override
    @TenantIgnore
    public WarningParameter getById(Long paramId) {
        return warningParameterMapper.selectById(paramId);
    }

    @Override
    @TenantIgnore
    public List<WarningParameter> getList(QueryWrapper<WarningParameter> ge) {
        return warningParameterMapper.selectList(ge);
    }
}