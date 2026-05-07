package top.rangming.nrv.module.nrv.admin.dal.mysql.ops;

import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.ops.WarningParameter;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
@DS("nrvsp")
public interface WarningParameterMapper extends BaseMapperX<WarningParameter> {
}

