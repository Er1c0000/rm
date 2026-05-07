package top.rangming.nrv.module.nrv.admin.service.position;

import cn.hutool.core.util.StrUtil;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import top.rangming.nrv.module.nrv.admin.controller.admin.position.vo.PositionVehicleTraceReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.position.PositionVehicleTraceDO;
import top.rangming.nrv.module.nrv.admin.dal.mongo.position.PositionVehicleTraceMapper;

import javax.annotation.Resource;
import java.time.ZoneId;
import java.util.List;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;

@Service
public class PositionVehicleTraceServiceImpl implements PositionVehicleTraceService {

    @Resource
    private PositionVehicleTraceMapper positionVehicleTraceMapper;
    @Resource
    protected MongoTemplate mongoTemplate;

    @Override
    public List<PositionVehicleTraceDO> getTraceByVehicleNo(PositionVehicleTraceReqVO reqVO) {
        Query query = new Query();

        // 添加车牌号查询条件
        if (!StrUtil.isEmpty(reqVO.getVehicleNo())) {
            query.addCriteria(Criteria.where("vehicleNo").is(reqVO.getVehicleNo()));
        }

        // 统一使用东八区时区
        ZoneId chinaZone = ZoneId.of("Asia/Shanghai");

        Criteria timeCriteria = Criteria.where("positionTime");

        if (!StrUtil.isEmpty(reqVO.getStartTime())) {
            long startTimestamp = parseTimeStringToTimestamp(reqVO.getStartTime(), chinaZone);
            timeCriteria = timeCriteria.gte(startTimestamp);
        }

        if (!StrUtil.isEmpty(reqVO.getEndTime())) {
            long endTimestamp = parseTimeStringToTimestamp(reqVO.getEndTime(), chinaZone);
            timeCriteria = timeCriteria.lte(endTimestamp);
        }

        // 只有当至少一个时间条件存在时才添加
        if (!StrUtil.isEmpty(reqVO.getStartTime()) || !StrUtil.isEmpty(reqVO.getEndTime())) {
            query.addCriteria(timeCriteria);
        }

        query.with(Sort.by(Sort.Direction.ASC, "positionTime"));

//        PositionVehicleTraceDO positionVehicleTraceDO = BeanUtils.toBean(reqVO, PositionVehicleTraceDO.class);
//        return positionVehicleTraceMapper.findList(positionVehicleTraceDO);

        return mongoTemplate.find(query, PositionVehicleTraceDO.class, "PositionVehicleTrace");

    }

    /**
     * 将时间字符串转换为时间戳（秒）
     * @param timeStr 时间字符串，格式：yyyyMMddHHmmss，例如 "20250910000010"
     * @param zoneId 时区
     * @return 时间戳（秒）
     */
    private long parseTimeStringToTimestamp(String timeStr, ZoneId zoneId) {
        try {
            // 定义解析格式
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

            // 解析为 LocalDateTime
            LocalDateTime localDateTime = LocalDateTime.parse(timeStr, formatter);

            // 转换为时间戳（秒）
            return localDateTime.atZone(zoneId).toInstant().getEpochSecond();
        } catch (Exception e) {
            System.err.println("时间字符串解析失败: " + timeStr);
            e.printStackTrace();
            throw new IllegalArgumentException("时间格式错误，正确格式为：yyyyMMddHHmmss，例如：20250910000010");
        }
    }

}
