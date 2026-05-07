package top.rangming.nrv.module.nrv.admin.dal.mysql.stad;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Param;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverRunDayDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;

import java.util.List;
import java.util.Map;

/**
 * 驾驶员日营运情况统计 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadDriverRunDayMapper extends BaseMapperX<StadDriverRunDayDO> {

    default PageResult<StadDriverRunDayDO> selectPage(StadDriverRunDayPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadDriverRunDayDO>()
                .betweenIfPresent(StadDriverRunDayDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadDriverRunDayDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadDriverRunDayDO::getCompanyId, reqVO.getCompanyId())
                .likeIfPresent(StadDriverRunDayDO::getDriverName, reqVO.getDriverName())
                .eqIfPresent(StadDriverRunDayDO::getLicenseId, reqVO.getLicenseId())
                .eqIfPresent(StadDriverRunDayDO::getIsAllowPerson, reqVO.getIsAllowPerson())
                .eqIfPresent(StadDriverRunDayDO::getOrderCount, reqVO.getOrderCount())
                .eqIfPresent(StadDriverRunDayDO::getDriveMile, reqVO.getDriveMile())
                .betweenIfPresent(StadDriverRunDayDO::getDriveTime, reqVO.getDriveTime())
                .eqIfPresent(StadDriverRunDayDO::getFactPrice, reqVO.getFactPrice())
                .betweenIfPresent(StadDriverRunDayDO::getOnLineTime, reqVO.getOnLineTime())
//                .betweenIfPresent(StadDriverRunDayDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadDriverRunDayDO::getId));
    }

    @MapKey("date")
    List<Map<String, Object>> selectByDistractCodeAndCompanyIdAndAllowType(@Param("distractCodes") String distractCodes,
                                                                           @Param("companyId") String companyId,
                                                                           @Param("allowType") Integer allowType,
                                                                           @Param("currentMonthTable") String currentMonthTable,
                                                                           @Param("previousMonthTable") String previousMonthTable);

}