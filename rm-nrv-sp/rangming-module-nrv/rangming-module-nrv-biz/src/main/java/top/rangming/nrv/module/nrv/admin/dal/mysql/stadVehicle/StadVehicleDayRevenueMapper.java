package top.rangming.nrv.module.nrv.admin.dal.mysql.stadVehicle;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import org.springframework.util.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehicleDayRevenueDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 车辆日营收情况统计 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadVehicleDayRevenueMapper extends BaseMapperX<StadVehicleDayRevenueDO> {

    default PageResult<StadVehicleDayRevenueDO> selectPage(StadVehicleDayRevenuePageReqVO reqVO) {
        // 1. 获取前端传入的时间数组（起始、结束时间字符串）
        String[] showDateStrs = reqVO.getShowDate();
        String startDbDate = null; // 转换后用于数据库查询的起始日期（yyyyMMdd）
        String endDbDate = null;   // 转换后用于数据库查询的结束日期（yyyyMMdd）

        // 2. 解析起始时间并转换为数据库格式（yyyyMMdd）
        if (showDateStrs != null && showDateStrs.length >= 1) {
            String startInput = showDateStrs[0];
            if (startInput != null && !startInput.trim().isEmpty()) {
                try {
                    // 解析前端时间字符串为LocalDateTime（使用项目已有格式）
                    LocalDateTime startDateTime = LocalDateTime.parse(
                            startInput,
                            DateTimeFormatter.ofPattern(FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
                    );
                    // 转换为数据库存储的yyyyMMdd格式字符串
                    startDbDate = startDateTime.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
                } catch (DateTimeParseException e) {
                    // 解析失败：可记录日志，此处视为无起始条件
                }
            }
        }

        // 3. 解析结束时间并转换为数据库格式（yyyyMMdd）
        if (showDateStrs != null && showDateStrs.length >= 2) {
            String endInput = showDateStrs[1];
            if (endInput != null && !endInput.trim().isEmpty()) {
                try {
                    // 解析前端时间字符串为LocalDateTime
                    LocalDateTime endDateTime = LocalDateTime.parse(
                            endInput,
                            DateTimeFormatter.ofPattern(FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
                    );
                    // 转换为数据库存储的yyyyMMdd格式字符串
                    endDbDate = endDateTime.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
                } catch (DateTimeParseException e) {
                    // 解析失败：可记录日志，此处视为无结束条件
                }
            }
        }

        // 4. 新增逻辑：处理公司名称/简称模糊查询
        String companyName = reqVO.getCompanyName();
        // 构建查询条件
        LambdaQueryWrapperX<StadVehicleDayRevenueDO> queryWrapper = new LambdaQueryWrapperX<>();

        // 4.1 添加工司名称匹配条件（子查询关联 base_info_company 表）
        if (StringUtils.hasText(companyName)) {
            // 手动添加参数到 Map，确保 MyBatis 能识别 #{companyName}
            queryWrapper.getParamNameValuePairs().put("companyName", companyName);
            // 子查询：模糊匹配公司全称（company_name）或简称（company_name_alias）
            String subQuery = "SELECT company_id FROM base_info_company " +
                    "WHERE company_name LIKE CONCAT('%', #{companyName}, '%') " +
                    "OR company_name_alias LIKE CONCAT('%', #{companyName}, '%')";
            // 主表 company_id 需在子查询结果中
            queryWrapper.inSql(StadVehicleDayRevenueDO::getCompanyId, subQuery);
        }

        queryWrapper
                .betweenIfPresent(StadVehicleDayRevenueDO::getShowDate, startDbDate, endDbDate)
                .eqIfPresent(StadVehicleDayRevenueDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadVehicleDayRevenueDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(StadVehicleDayRevenueDO::getVehicleNo, reqVO.getVehicleNo())
                .eqIfPresent(StadVehicleDayRevenueDO::getIsAllowVehicle, reqVO.getIsAllowVehicle())
                .eqIfPresent(StadVehicleDayRevenueDO::getOrderCount, reqVO.getOrderCount())
                .eqIfPresent(StadVehicleDayRevenueDO::getDriveMile, reqVO.getDriveMile())
                .betweenIfPresent(StadVehicleDayRevenueDO::getDriveTime, reqVO.getDriveTime())
                .eqIfPresent(StadVehicleDayRevenueDO::getFactPrice, reqVO.getFactPrice())
                .betweenIfPresent(StadVehicleDayRevenueDO::getOnLineTime, reqVO.getOnLineTime())
                .eqIfPresent(StadVehicleDayRevenueDO::getOrderCount7, reqVO.getOrderCount7())
                .eqIfPresent(StadVehicleDayRevenueDO::getDriveMile7, reqVO.getDriveMile7())
                .eqIfPresent(StadVehicleDayRevenueDO::getDriveTime7, reqVO.getDriveTime7())
                .eqIfPresent(StadVehicleDayRevenueDO::getFactPrice7, reqVO.getFactPrice7())
                .eqIfPresent(StadVehicleDayRevenueDO::getOrderCount30, reqVO.getOrderCount30())
                .eqIfPresent(StadVehicleDayRevenueDO::getDriveMile30, reqVO.getDriveMile30())
                .eqIfPresent(StadVehicleDayRevenueDO::getDriveTime30, reqVO.getDriveTime30())
                .eqIfPresent(StadVehicleDayRevenueDO::getFactPrice30, reqVO.getFactPrice30())
                .betweenIfPresent(StadVehicleDayRevenueDO::getCreateTime, reqVO.getCreateTime());

        // 5. 执行分页查询并返回结果
        return selectPage(reqVO, queryWrapper);
    }

}