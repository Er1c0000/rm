package top.rangming.nrv.module.nrv.admin.dal.mysql.operate;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.OperatePayPageReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperateArriveDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperatePayDO;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Mapper
@DS("nrvsp")
public interface OperatePayMapper extends BaseMapperX<OperatePayDO> {

    //    default PageResult<OperatePayDO> selectPage(OperatePayPageReqVO reqVO) {
//        return selectPage(reqVO, new LambdaQueryWrapperX<OperatePayDO>()
//                        .leIfPresent(OperatePayDO::getId, reqVO.getId())
//                        .eqIfPresent(OperatePayDO::getCompanyId, reqVO.getCompanyId())
//                        .eqIfPresent(OperatePayDO::getOrderId, reqVO.getOrderId())
//                        .eqIfPresent(OperatePayDO::getLicenseId, reqVO.getLicenseId())
//                        .likeIfPresent(OperatePayDO::getVehicleNo, reqVO.getVehicleNo())
//                        .eqIfPresent(OperatePayDO::getOnArea, reqVO.getOnArea())
//                        .betweenIfPresent(OperatePayDO::getPayTime,
//                                reqVO.getStartTime() != null ? reqVO.getStartTime().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) : null,
//                                reqVO.getEndTime() != null ? reqVO.getEndTime().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) : null)
//                        .orderByDesc(OperatePayDO::getDepTime)
//        );
//    }
    default PageResult<OperatePayDO> selectPage(OperatePayPageReqVO reqVO) {
        // 定义时间格式化器（与数据库存储格式匹配）
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

        // 从payTime数组中提取起止时间并格式化
        LocalDateTime[] payTimeArray = reqVO.getPayTime();
        String startStr = null;
        String endStr = null;
        if (payTimeArray != null && payTimeArray.length >= 1) {
            startStr = payTimeArray[0] != null ? payTimeArray[0].format(formatter) : null;
        }
        if (payTimeArray != null && payTimeArray.length >= 2) {
            endStr = payTimeArray[1] != null ? payTimeArray[1].format(formatter) : null;
        }

        return selectPage(reqVO, new LambdaQueryWrapperX<OperatePayDO>()
                .leIfPresent(OperatePayDO::getId, reqVO.getId())
                .eqIfPresent(OperatePayDO::getCompanyId, reqVO.getCompanyId())
                .likeIfPresent(OperatePayDO::getOrderId, reqVO.getOrderId())
                .eqIfPresent(OperatePayDO::getLicenseId, reqVO.getLicenseId())
                .likeIfPresent(OperatePayDO::getVehicleNo, reqVO.getVehicleNo())
                .eqIfPresent(OperatePayDO::getOnArea, reqVO.getOnArea())
                .betweenIfPresent(OperatePayDO::getPayTime, startStr, endStr)
                .orderByDesc(OperatePayDO::getDepTime)
        );
    }

    List<Map<String, Object>> countByCompany(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    OperateArriveDO selectArriveByOrderId(@Param("orderId") String orderId);

}
