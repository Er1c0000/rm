package top.rangming.gs.dt169.service.record;

import top.rangming.gs.dt169.dal.dataobject.record.TeachTimeDO;

import java.util.List;

public interface RecordTimeService {


    List<TeachTimeDO> getMinuteInfo(String recnum);
}
