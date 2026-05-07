package top.rangming.nrv.module.nrv.admin.service.ops;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.ops.WarningParameter;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface IWarningParameterService{
    WarningParameter getById(Long paramId);

    List<WarningParameter> getList(QueryWrapper<WarningParameter> ge);
}
