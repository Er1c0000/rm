package top.rangming.nrv.module.nrv.admin.dal.mysql.ops;

import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.ops.JobSchema;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
@DS("nrvsp")
public interface JobSchemaMapper extends BaseMapperX<JobSchema> {
    List<JobSchema> selectAll();

    void updateParamId(JobSchema var1);
}