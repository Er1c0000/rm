package top.rangming.dt.module.dt.service.record;

import top.rangming.dt.module.dt.dal.dataobject.record.TeachTimeDO;

import java.util.List;

public interface RecordTimeService {


    List<TeachTimeDO> getMinuteInfo(String recnum);
}
