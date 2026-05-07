package com.dtsp.monitor.data.system.pub.mapper;

import org.apache.ibatis.annotations.Param;

public interface CommonMapper {

    int changeSyncStatus(String changeType, String[] ids, Integer syncStatus);

    int changeCheckStatus(String changeType, String[] ids, Integer checkStatus);

    int changeBlackStatus(String changeType, String[] ids, Integer blackStatus);

    int changeBusistatus(String changeType, String[] ids, Integer newbusistatus);
}
