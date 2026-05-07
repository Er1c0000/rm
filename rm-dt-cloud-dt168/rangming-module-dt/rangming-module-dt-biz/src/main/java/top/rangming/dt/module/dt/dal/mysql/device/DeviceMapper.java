package top.rangming.dt.module.dt.dal.mysql.device;

import java.util.*;

import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.dt.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.dt.module.dt.dal.dataobject.device.DeviceDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.dt.module.dt.controller.admin.device.vo.*;

/**
 * 计时终端 Mapper
 *
 * @author KB
 */
@Mapper
public interface DeviceMapper extends BaseMapperX<DeviceDO> {

    default PageResult<DeviceDO> selectPage(DevicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DeviceDO>()
                .eqIfPresent(DeviceDO::getDevnum, reqVO.getDevnum())
                .likeIfPresent(DeviceDO::getSchoolName, reqVO.getSchoolName())
                .eqIfPresent(DeviceDO::getTermtype, reqVO.getTermtype())
                .eqIfPresent(DeviceDO::getBindCarnum, reqVO.getBindCarnum())
                .eqIfPresent(DeviceDO::getBindStatus, reqVO.getBindStatus())
                .eqIfPresent(DeviceDO::getSyncStatus, reqVO.getSyncStatus())
                .eqIfPresent(DeviceDO::getCheckStatus, reqVO.getCheckStatus())
                .eqIfPresent(DeviceDO::getBlackStatus, reqVO.getBlackStatus())
                .eqIfPresent(DeviceDO::getDelstatus, reqVO.getDelstatus())
                .orderByDesc(DeviceDO::getId));
    }

}