package top.rangming.nrv.module.nrv.admin.service.contrast;

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.DriverCompareLicensePageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.DriverCompareLicenseSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.DriverCompareLicenseDO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.contrast.DriverCompareLicenseMapper;

import javax.annotation.Resource;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.DRIVER_COMPARE_LICENSE_NOT_EXISTS;

/**
 * 司机有无资格证统计 Service 实现类
 *
 * @author 让明开发
 */
@Service
@Validated
public class DriverCompareLicenseServiceImpl implements DriverCompareLicenseService {

    @Resource
    private DriverCompareLicenseMapper driverCompareLicenseMapper;

    @Override
    public Long createDriverCompareLicense(DriverCompareLicenseSaveReqVO createReqVO) {
        // 插入
        DriverCompareLicenseDO driverCompareLicense = BeanUtils.toBean(createReqVO, DriverCompareLicenseDO.class);
        driverCompareLicenseMapper.insert(driverCompareLicense);
        // 返回
        return driverCompareLicense.getId();
    }

    @Override
    public void updateDriverCompareLicense(DriverCompareLicenseSaveReqVO updateReqVO) {
        // 校验存在
        validateDriverCompareLicenseExists(updateReqVO.getId());
        // 更新
        DriverCompareLicenseDO updateObj = BeanUtils.toBean(updateReqVO, DriverCompareLicenseDO.class);
        driverCompareLicenseMapper.updateById(updateObj);
    }

    @Override
    public void deleteDriverCompareLicense(Long id) {
        // 校验存在
        validateDriverCompareLicenseExists(id);
        // 删除
        driverCompareLicenseMapper.deleteById(id);
    }

    private void validateDriverCompareLicenseExists(Long id) {
        if (driverCompareLicenseMapper.selectById(id) == null) {
            throw exception(DRIVER_COMPARE_LICENSE_NOT_EXISTS);
        }
    }

    @Override
    public DriverCompareLicenseDO getDriverCompareLicense(Long id) {
        return driverCompareLicenseMapper.selectById(id);
    }

    // 定义时间格式化器（线程安全，可全局复用）
    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                    .withZone(ZoneId.of("GMT+8")); // 强制使用北京时间，避免时区问题

    @Override
    public PageResult<DriverCompareLicenseDO> getDriverCompareLicensePage(DriverCompareLicensePageReqVO pageReqVO) {
        // 1. 查询分页数据
        PageResult<DriverCompareLicenseDO> result = driverCompareLicenseMapper.selectPage(pageReqVO);

        // 2. 遍历列表，转换updateTime为字符串并赋值给updateTimeStr
        List<DriverCompareLicenseDO> dataList = result.getList();
        if (dataList != null && !dataList.isEmpty()) {
            for (DriverCompareLicenseDO item : dataList) {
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
    public void createOrUpdateRecord(DriverCompareLicenseSaveReqVO licenseRecord) {
        // 步骤1：查询是否存在该licenseNo的记录
        DriverCompareLicenseDO existing = driverCompareLicenseMapper.selectByLicenseNo(licenseRecord.getLicenseNo());

        if (existing == null) {
            // 步骤2：不存在则插入
            driverCompareLicenseMapper.insertDo(licenseRecord);
        } else {
            // 步骤3：存在则更新
            driverCompareLicenseMapper.updateByLicenseNo(licenseRecord);
        }

    }

}