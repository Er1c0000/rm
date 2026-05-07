package top.rangming.nrv.module.nrv.admin.dal.mysql.driverpunish;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.date.LocalDateTimeUtils;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.driverpunish.vo.DriverPunishPageReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.driverpunish.DriverPunishDO;
import org.springframework.util.StringUtils;
/**
 * 驾驶员处罚信息 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface DriverPunishMapper extends BaseMapperX<DriverPunishDO> {

    default PageResult<DriverPunishDO> selectPage(DriverPunishPageReqVO reqVO) {
        // 1. 获取前端传入的公司名称（全称/简称）
        String companyName = reqVO.getCompanyName();

        // 2. 构建查询条件
        LambdaQueryWrapperX<DriverPunishDO> queryWrapper = new LambdaQueryWrapperX<DriverPunishDO>()
                .eqIfPresent(DriverPunishDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(DriverPunishDO::getLicenseId, reqVO.getLicenseId())
                .betweenIfPresent(DriverPunishDO::getPunishTime, LocalDateTimeUtils.localDateTimeToLong(reqVO.getPunishTime()))
                .eqIfPresent(DriverPunishDO::getPunishReason, reqVO.getPunishReason())
                .eqIfPresent(DriverPunishDO::getPunishResult, reqVO.getPunishResult())
                .eqIfPresent(DriverPunishDO::getReserved, reqVO.getReserved())
                .eqIfPresent(DriverPunishDO::getInsertTime, reqVO.getInsertTime())
                .eqIfPresent(DriverPunishDO::getModifyTime, reqVO.getModifyTime())
                .eqIfPresent(DriverPunishDO::getOnArea, reqVO.getOnArea())
                .likeIfPresent(DriverPunishDO::getDriverName, reqVO.getDriverName())
                .orderByDesc(DriverPunishDO::getPunishTime); // 添加按punishTime降序排序

        // 3. 添加工司名称模糊匹配条件（使用apply方法+占位符传递参数）
        if (StringUtils.hasText(companyName)) {
            // 子查询条件：通过{0}占位符接收companyName参数
            String applySql = "company_id IN (" +
                    "SELECT company_id FROM base_info_company " +
                    "WHERE company_name LIKE CONCAT('%', {0}, '%') " + // 匹配全称，{0}对应第一个参数
                    "OR company_name_alias LIKE CONCAT('%', {0}, '%')" + // 匹配简称，{0}复用同一个参数
                    ")";
            // 传递参数：companyName作为第一个参数，MyBatis会自动绑定
            queryWrapper.apply(applySql, companyName);
        }

        // 4. 执行分页查询并返回结果
        return selectPage(reqVO, queryWrapper);
    }
//    default PageResult<DriverPunishDO> selectPage(DriverPunishPageReqVO reqVO) {
//        return selectPage(reqVO, new LambdaQueryWrapperX<DriverPunishDO>()
//                .eqIfPresent(DriverPunishDO::getCompanyId, reqVO.getCompanyId())
//                .eqIfPresent(DriverPunishDO::getLicenseId, reqVO.getLicenseId())
//                .betweenIfPresent(DriverPunishDO::getPunishTime, LocalDateTimeUtils.localDateTimeToLong(reqVO.getPunishTime()))
//                .eqIfPresent(DriverPunishDO::getPunishReason, reqVO.getPunishReason())
//                .eqIfPresent(DriverPunishDO::getPunishResult, reqVO.getPunishResult())
//                .eqIfPresent(DriverPunishDO::getReserved, reqVO.getReserved())
//                .eqIfPresent(DriverPunishDO::getInsertTime, reqVO.getInsertTime())
//                .eqIfPresent(DriverPunishDO::getModifyTime, reqVO.getModifyTime())
//                .eqIfPresent(DriverPunishDO::getOnArea, reqVO.getOnArea())
//                .likeIfPresent(DriverPunishDO::getDriverName, reqVO.getDriverName())
//                .orderByDesc(DriverPunishDO::getId));
//    }

}