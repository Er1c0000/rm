package top.rangming.dt.module.dt.service.record;


import top.rangming.dt.module.dt.dal.dataobject.record.TeachTimeDO;
import top.rangming.dt.module.dt.dal.mysql.record.TeachTimeMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class RecordTimeServiceImpl implements RecordTimeService{


    @Resource
    private TeachTimeMapper teachTimeMapper;
    @Override
    public List<TeachTimeDO> getMinuteInfo(String recnum) {
        return teachTimeMapper.selectList(
                new QueryWrapper<TeachTimeDO>().eq("recnum", recnum)
        );
    }

}
