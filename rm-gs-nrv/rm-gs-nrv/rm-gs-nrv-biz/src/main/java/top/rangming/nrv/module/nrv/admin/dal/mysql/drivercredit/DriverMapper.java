package top.rangming.nrv.module.nrv.admin.dal.mysql.drivercredit;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.drivercredit.vo.DriverPageReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.drivercredit.DriverDO;

/**
 * 驾驶员信誉信息 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface DriverMapper extends BaseMapperX<DriverDO> {

    default PageResult<DriverDO> selectPage(DriverPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DriverDO>()
                .inIfPresent(DriverDO::getCompanyId, reqVO.getCompanyIds())
                .eqIfPresent(DriverDO::getLicenseId, reqVO.getLicenseId())
                .eqIfPresent(DriverDO::getLevel, reqVO.getLevel())
                .eqIfPresent(DriverDO::getTestDate, reqVO.getTestDate())
                .eqIfPresent(DriverDO::getTestDepartment, reqVO.getTestDepartment())
                .eqIfPresent(DriverDO::getReserved, reqVO.getReserved())
                .eqIfPresent(DriverDO::getInsertTime, reqVO.getInsertTime())
                .eqIfPresent(DriverDO::getModifyTime, reqVO.getModifyTime())
                .eqIfPresent(DriverDO::getOnArea, reqVO.getOnArea())
                .likeIfPresent(DriverDO::getDriverName, reqVO.getDriverName())
                .ne(DriverDO::getTestDate, 19700101)
                .orderByDesc(DriverDO::getId));
    }

}