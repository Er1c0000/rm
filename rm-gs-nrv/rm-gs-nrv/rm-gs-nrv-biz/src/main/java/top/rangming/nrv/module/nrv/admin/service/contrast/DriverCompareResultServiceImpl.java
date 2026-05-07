package top.rangming.nrv.module.nrv.admin.service.contrast;

import com.alibaba.fastjson.TypeReference;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

import top.rangming.nrv.framework.ip.core.utils.AreaUtils;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.DriverCompareResultDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.contrast.DriverCompareResultMapper;

import static org.hibernate.validator.internal.engine.messageinterpolation.el.RootResolver.FORMATTER;
import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 司机信息比对结果 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class DriverCompareResultServiceImpl implements DriverCompareResultService {

    @Resource
    private DriverCompareResultMapper driverCompareResultMapper;

    @Override
    public Long createDriverCompareResult(DriverCompareResultSaveReqVO createReqVO) {
        // 插入
        DriverCompareResultDO driverCompareResult = BeanUtils.toBean(createReqVO, DriverCompareResultDO.class);
        driverCompareResultMapper.insert(driverCompareResult);
        // 返回
        return driverCompareResult.getId();
    }

    @Override
    public void updateDriverCompareResult(DriverCompareResultSaveReqVO updateReqVO) {
        // 校验存在
        validateDriverCompareResultExists(updateReqVO.getId());
        // 更新
        DriverCompareResultDO updateObj = BeanUtils.toBean(updateReqVO, DriverCompareResultDO.class);
        driverCompareResultMapper.updateById(updateObj);
    }

    @Override
    public void deleteDriverCompareResult(Long id) {
        // 校验存在
        validateDriverCompareResultExists(id);
        // 删除
        driverCompareResultMapper.deleteById(id);
    }

    private void validateDriverCompareResultExists(Long id) {
        if (driverCompareResultMapper.selectById(id) == null) {
            throw exception(DRIVER_COMPARE_RESULT_NOT_EXISTS);
        }
    }

    @Override
    public DriverCompareResultDO getDriverCompareResult(Long id) throws JsonProcessingException {
        DriverCompareResultDO driverCompareResultDO = driverCompareResultMapper.selectById(id);
        if(driverCompareResultDO.getResultCode() == 1) {
            dataConvert(driverCompareResultDO);
        }
        return driverCompareResultDO;
    }
    @Override
    public DriverCompareResultDO getDriverCompareResultByNo(String driverId) {
        return driverCompareResultMapper.selectOne(
                new QueryWrapper<DriverCompareResultDO>()
                        .eq("license_no", driverId)
                        .orderByDesc("update_time")
                        .last("LIMIT 1")
        );
    }

    @Override
    public PageResult<DriverCompareResultDO> getDriverCompareResultPage(DriverCompareResultPageReqVO pageReqVO) {
        return driverCompareResultMapper.selectPage(pageReqVO);
    }

    @Override
    public List<Map<String, Object>> groupByAreaCount() {
        // 直接使用UTC+8时区的今天日期范围
        ZoneId beijingZone = ZoneId.of("Asia/Shanghai");

        // 获取北京时区的今天开始和结束时间
        LocalDateTime todayStartBeijing = LocalDate.now(beijingZone).atStartOfDay();
        LocalDateTime todayEndBeijing = todayStartBeijing.plusDays(1).minusNanos(1);

//        List<Map<String, Object>> resultList = driverCompareResultMapper.selectMaps(
//                new QueryWrapper<DriverCompareResultDO>()
//                        .eq("result_code", 2)
//                        .select("area", "COUNT(*) as count")
//                        .isNotNull("area")
//                        .between("update_time", todayStartBeijing, todayEndBeijing)
//                        .groupBy("area")
//                        .orderByDesc("count") // 按数量降序
//        );
        List<Map<String, Object>> resultList = driverCompareResultMapper.selectMaps(
                new QueryWrapper<DriverCompareResultDO>()
                        .eq("result_code", 2)
                        .select("area", "COUNT(*) as count")
                        .isNotNull("area")
                        .groupBy("area")
                        .orderByDesc("count") // 按数量降序
        );
        for (Map<String, Object> resultMap : resultList) {
            Integer area = (Integer)resultMap.get("area");
            String areaName = AreaUtils.format(area, "-");
            resultMap.put("area", areaName);
        }
        return resultList;
    }

    @Override
    public Long createOrUpdateResult(DriverCompareResultSaveReqVO createReqVO) {
        // 插入
        DriverCompareResultDO driverCompareResult = BeanUtils.toBean(createReqVO, DriverCompareResultDO.class);
        driverCompareResultMapper.insertOrUpdateResult(driverCompareResult);
        // 返回
        return driverCompareResult.getId();
    }


    private void dataConvert(DriverCompareResultDO driverCompareResultDO) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(driverCompareResultDO.getDiffDetail());

        List<Map<String, Object>> resultList = new ArrayList<>();

        for (Iterator<String> it = root.fieldNames(); it.hasNext(); ) {
            String key = it.next();
            JsonNode diffNode = root.get(key);

            Object adl = formatDateNode(diffNode.get("adlValue"));
            Object base = formatDateNode(diffNode.get("baseValue"));

            Map<String, Object> item = new HashMap<>();
            item.put("name", key);
            item.put("adl", adl);
            item.put("base", base);

            resultList.add(item);
        }

        String resultJson = mapper.writeValueAsString(resultList);
        driverCompareResultDO.setDiffDetail(resultJson);
    }

    private static Object formatDateNode(JsonNode node) {
        final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        if (node != null && node.isArray() && node.size() == 3) {
            int year = node.get(0).asInt();
            int month = node.get(1).asInt();
            int day = node.get(2).asInt();
            LocalDate date = LocalDate.of(year, month, day);
            return date.format(FORMATTER);
        } else if (node != null && node.isValueNode()) {
            return node.asText();
        }
        return null;
    }

}