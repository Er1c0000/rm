package top.rangming.nrv.module.nrv.admin.dal.mysql.contrast;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.CompanyCompareResultDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.*;

/**
 * 公司信息比对结果 Mapper
 *
 * @author 让明开发
 */
@DS("nrvgs")
@Mapper
public interface CompanyCompareResultMapper extends BaseMapperX<CompanyCompareResultDO> {

    default PageResult<CompanyCompareResultDO> selectPage(CompanyCompareResultPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CompanyCompareResultDO>()
                .eqIfPresent(CompanyCompareResultDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(CompanyCompareResultDO::getDepartId, reqVO.getDepartId())
                .eqIfPresent(CompanyCompareResultDO::getOrderId, reqVO.getOrderId())
                .eqIfPresent(CompanyCompareResultDO::getResultCode, reqVO.getResultCode())
                .eqIfPresent(CompanyCompareResultDO::getDiffDetail, reqVO.getDiffDetail())
                .betweenIfPresent(CompanyCompareResultDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(CompanyCompareResultDO::getArea, reqVO.getArea())
                .orderByDesc(CompanyCompareResultDO::getId));
    }

}