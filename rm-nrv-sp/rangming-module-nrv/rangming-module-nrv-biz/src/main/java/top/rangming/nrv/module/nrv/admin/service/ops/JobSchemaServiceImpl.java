package top.rangming.nrv.module.nrv.admin.service.ops;

import top.rangming.nrv.module.nrv.admin.dal.dataobject.ops.JobSchema;
import top.rangming.nrv.module.nrv.admin.dal.mysql.ops.JobSchemaMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobSchemaServiceImpl extends ServiceImpl<JobSchemaMapper, JobSchema> implements IJobSchemaService {
    public List<JobSchema> selectAll() {
        return this.baseMapper.selectAll();
    }

    public void updateParamId(JobSchema jobSchema) {
        this.baseMapper.updateParamId(jobSchema);
    }
}

