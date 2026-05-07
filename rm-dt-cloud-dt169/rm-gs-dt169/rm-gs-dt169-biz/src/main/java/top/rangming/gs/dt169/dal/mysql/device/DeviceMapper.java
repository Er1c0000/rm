package top.rangming.gs.dt169.dal.mysql.device;

import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.gs.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.gs.dt169.controller.admin.device.vo.DevicePageReqVO;
import top.rangming.gs.dt169.dal.dataobject.device.DeviceDO;
import org.apache.ibatis.annotations.Mapper;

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
                .eqIfPresent(DeviceDO::getDeleted, reqVO.getDelstatus())
                .orderByDesc(DeviceDO::getId));
    }

}