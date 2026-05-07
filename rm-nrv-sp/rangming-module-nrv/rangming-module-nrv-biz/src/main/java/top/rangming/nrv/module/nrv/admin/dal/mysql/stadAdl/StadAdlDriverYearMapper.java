package top.rangming.nrv.module.nrv.admin.dal.mysql.stadAdl;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadAdl.StadAdlDriverYearDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo.*;

/**
 * 行政审批驾驶员年龄汇总 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadAdlDriverYearMapper extends BaseMapperX<StadAdlDriverYearDO> {

    default PageResult<StadAdlDriverYearDO> selectPage(StadAdlDriverYearPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadAdlDriverYearDO>()
                .betweenIfPresent(StadAdlDriverYearDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadAdlDriverYearDO::getAge017, reqVO.getAge017())
                .eqIfPresent(StadAdlDriverYearDO::getAge1828, reqVO.getAge1828())
                .eqIfPresent(StadAdlDriverYearDO::getAge2938, reqVO.getAge2938())
                .eqIfPresent(StadAdlDriverYearDO::getAge3948, reqVO.getAge3948())
                .eqIfPresent(StadAdlDriverYearDO::getAge4958, reqVO.getAge4958())
                .eqIfPresent(StadAdlDriverYearDO::getAge59, reqVO.getAge59())
//                .betweenIfPresent(StadAdlDriverYearDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadAdlDriverYearDO::getId));
    }

}