package top.rangming.nrv.module.nrv.admin.dal.mysql.progress;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Param;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.progress.ProgressDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.progress.vo.*;

/**
 * 订单过程 Mapper
 *
 * @author 让明开发
 */
@Mapper
@DS("nrvsp")
public interface ProgressMapper extends BaseMapperX<ProgressDO> {

    /**
     * 分页查询订单过程信息（关联order_create表）
     *
     * @param pageReqVO 分页查询参数
     * @return 分页结果
     */
    @TenantIgnore
// 修改返回类型为 IPage
    IPage<ProgressDO> selectPage(IPage<ProgressDO> page, @Param("pageReqVO")ProgressPageReqVO pageReqVO);

    ProgressDO getByOrderId(String orderId);

//    default PageResult<ProgressDO> selectPage(ProgressPageReqVO reqVO) {
//        return selectPage(reqVO, new LambdaQueryWrapperX<ProgressDO>()
//                .eqIfPresent(ProgressDO::getAddress, reqVO.getAddress())
//                .eqIfPresent(ProgressDO::getCompanyId, reqVO.getCompanyId())
//                .betweenIfPresent(ProgressDO::getOrderTime, reqVO.getOrderTime())
//                .betweenIfPresent(ProgressDO::getDepartTime, reqVO.getDepartTime())
//                .eqIfPresent(ProgressDO::getDeparture, reqVO.getDeparture())
//                .eqIfPresent(ProgressDO::getDestination, reqVO.getDestination())
//                .eqIfPresent(ProgressDO::getLicenseId, reqVO.getLicenseId())
//                .eqIfPresent(ProgressDO::getVehicleNo, reqVO.getVehicleNo())
//                .betweenIfPresent(ProgressDO::getDepTime, reqVO.getDepTime())
//                .betweenIfPresent(ProgressDO::getDestTime, reqVO.getDestTime())
//                .eqIfPresent(ProgressDO::getIsOrderCreate, reqVO.getIsOrderCreate())
//                .eqIfPresent(ProgressDO::getIsOrderMatch, reqVO.getIsOrderMatch())
//                .eqIfPresent(ProgressDO::getIsOrderCancel, reqVO.getIsOrderCancel())
//                .eqIfPresent(ProgressDO::getIsOperateDepart, reqVO.getIsOperateDepart())
//                .eqIfPresent(ProgressDO::getIsOperateArrive, reqVO.getIsOperateArrive())
//                .eqIfPresent(ProgressDO::getIsOperatePay, reqVO.getIsOperatePay())
//                .eqIfPresent(ProgressDO::getReserved, reqVO.getReserved())
//                .eqIfPresent(ProgressDO::getReserved1, reqVO.getReserved1())
//                .orderByDesc(ProgressDO::getOrderId));
//    }

}