package top.rangming.nrv.module.nrv.admin.dal.mysql.stad;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.MapKey;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOperate.StadOperatePayDayOrder24hDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadOperate.vo.*;

/**
 * 24小时订单 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadOperatePayDayOrder24hMapper extends BaseMapperX<StadOperatePayDayOrder24hDO> {

    default PageResult<StadOperatePayDayOrder24hDO> selectPage(StadOperatePayDayOrder24hPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadOperatePayDayOrder24hDO>()
                .betweenIfPresent(StadOperatePayDayOrder24hDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime01, reqVO.getOrdertime01())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime12, reqVO.getOrdertime12())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime23, reqVO.getOrdertime23())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime34, reqVO.getOrdertime34())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime45, reqVO.getOrdertime45())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime56, reqVO.getOrdertime56())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime67, reqVO.getOrdertime67())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime78, reqVO.getOrdertime78())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime89, reqVO.getOrdertime89())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime910, reqVO.getOrdertime910())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime1011, reqVO.getOrdertime1011())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime1112, reqVO.getOrdertime1112())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime1213, reqVO.getOrdertime1213())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime1314, reqVO.getOrdertime1314())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime1415, reqVO.getOrdertime1415())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime1516, reqVO.getOrdertime1516())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime1617, reqVO.getOrdertime1617())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime1718, reqVO.getOrdertime1718())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime1819, reqVO.getOrdertime1819())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime1920, reqVO.getOrdertime1920())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime2021, reqVO.getOrdertime2021())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime2122, reqVO.getOrdertime2122())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime2223, reqVO.getOrdertime2223())
                .eqIfPresent(StadOperatePayDayOrder24hDO::getOrdertime2324, reqVO.getOrdertime2324())
                .betweenIfPresent(StadOperatePayDayOrder24hDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadOperatePayDayOrder24hDO::getId));
    }

    @MapKey("00时")
    List<Map<String, Object>> OrderLastDay();

    @MapKey("00时")
    List<Map<String, Object>> OrderLastMonth();

    @MapKey("00时")
    List<Map<String, Object>> OrderLastWeek();

}