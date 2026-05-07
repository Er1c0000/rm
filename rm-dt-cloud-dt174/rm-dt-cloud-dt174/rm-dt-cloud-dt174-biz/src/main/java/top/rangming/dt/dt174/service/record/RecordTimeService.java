package top.rangming.dt.dt174.service.record;

import top.rangming.dt.dt174.dal.dataobject.record.TeachTimeDO;

import java.util.List;

public interface RecordTimeService {


    List<TeachTimeDO> getMinuteInfo(String recnum);
}
