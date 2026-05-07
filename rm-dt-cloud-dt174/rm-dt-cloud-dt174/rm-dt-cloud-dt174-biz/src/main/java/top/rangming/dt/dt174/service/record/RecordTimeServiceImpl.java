package top.rangming.dt.dt174.service.record;


import top.rangming.dt.dt174.dal.dataobject.record.TeachTimeDO;
import top.rangming.dt.dt174.dal.mysql.record.TeachTimeMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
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
