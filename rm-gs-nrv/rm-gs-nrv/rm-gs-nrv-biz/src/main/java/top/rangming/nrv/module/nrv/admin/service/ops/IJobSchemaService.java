package top.rangming.nrv.module.nrv.admin.service.ops;

import top.rangming.nrv.module.nrv.admin.dal.dataobject.ops.JobSchema;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface IJobSchemaService extends IService<JobSchema> {
    List<JobSchema> selectAll();

    void updateParamId(JobSchema var1);
}