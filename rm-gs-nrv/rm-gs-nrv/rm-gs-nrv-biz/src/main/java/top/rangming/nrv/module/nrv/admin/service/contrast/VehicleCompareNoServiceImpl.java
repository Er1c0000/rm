package top.rangming.nrv.module.nrv.admin.service.contrast;

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.VehicleCompareNoPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.VehicleCompareNoSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.DriverCompareLicenseDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.VehicleCompareNoDO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.contrast.VehicleCompareNoMapper;

import javax.annotation.Resource;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.VEHICLE_COMPARE_NO_NOT_EXISTS;

/**
 * 车辆信息有无统计 Service 实现类
 *
 * @author 让明开发
 */
@Service
@Validated
public class VehicleCompareNoServiceImpl implements VehicleCompareNoService {

    @Resource
    private VehicleCompareNoMapper vehicleCompareNoMapper;

    @Override
    public Long createVehicleCompareNo(VehicleCompareNoSaveReqVO createReqVO) {
        // 插入
        VehicleCompareNoDO vehicleCompareNo = BeanUtils.toBean(createReqVO, VehicleCompareNoDO.class);
        vehicleCompareNoMapper.insert(vehicleCompareNo);
        // 返回
        return vehicleCompareNo.getId();
    }

    @Override
    public void updateVehicleCompareNo(VehicleCompareNoSaveReqVO updateReqVO) {
        // 校验存在
        validateVehicleCompareNoExists(updateReqVO.getId());
        // 更新
        VehicleCompareNoDO updateObj = BeanUtils.toBean(updateReqVO, VehicleCompareNoDO.class);
        vehicleCompareNoMapper.updateById(updateObj);
    }

    @Override
    public void deleteVehicleCompareNo(Long id) {
        // 校验存在
        validateVehicleCompareNoExists(id);
        // 删除
        vehicleCompareNoMapper.deleteById(id);
    }

    private void validateVehicleCompareNoExists(Long id) {
        if (vehicleCompareNoMapper.selectById(id) == null) {
            throw exception(VEHICLE_COMPARE_NO_NOT_EXISTS);
        }
    }

    @Override
    public VehicleCompareNoDO getVehicleCompareNo(Long id) {
        return vehicleCompareNoMapper.selectById(id);
    }

    // 定义时间格式化器（线程安全，可全局复用）
    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                    .withZone(ZoneId.of("GMT+8")); // 强制使用北京时间，避免时区问题

    @Override
    public PageResult<VehicleCompareNoDO> getVehicleCompareNoPage(VehicleCompareNoPageReqVO pageReqVO) {
        if (pageReqVO.getCreateTime() != null && !pageReqVO.getCreateTime().isEmpty()) {
            LocalDateTime startOfDay = LocalDateTime.parse(pageReqVO.getCreateTime() + "T00:00:00");
            LocalDateTime endOfDay = LocalDateTime.parse(pageReqVO.getCreateTime() + "T23:59:59");

            pageReqVO.setBetweenTime(new LocalDateTime[]{startOfDay, endOfDay});
        }
        // 1. 查询分页数据
        PageResult<VehicleCompareNoDO> result = vehicleCompareNoMapper.selectPage(pageReqVO);

        // 2. 遍历列表，转换updateTime为字符串并赋值给updateTimeStr
        List<VehicleCompareNoDO> dataList = result.getList();
        if (dataList != null && !dataList.isEmpty()) {
            for (VehicleCompareNoDO item : dataList) {
                LocalDateTime updateTime = item.getUpdateTime();
                if (updateTime != null) {
                    // 直接格式化LocalDateTime为指定字符串格式
                    String formattedTime = DATE_TIME_FORMATTER.format(updateTime);
                    item.setUpdateTimeStr(formattedTime);
                } else {
                    // 若updateTime为null，可设置空字符串或默认值
                    item.setUpdateTimeStr("");
                }
            }
        }

        return result;
    }

    @Override
    public void createOrUpdateRecord(VehicleCompareNoSaveReqVO vehicleRecord) {
        // 步骤1：查询是否存在该vehicleNo的记录
        VehicleCompareNoDO existing = vehicleCompareNoMapper.selectByVehicleNo(vehicleRecord.getVehicleNo());

        if (existing == null) {
            // 步骤2：不存在则插入
            vehicleCompareNoMapper.insertDo(vehicleRecord);
        } else {
            // 步骤3：存在则更新
            vehicleCompareNoMapper.updateByVehicleNo(vehicleRecord);
        }
    }

}