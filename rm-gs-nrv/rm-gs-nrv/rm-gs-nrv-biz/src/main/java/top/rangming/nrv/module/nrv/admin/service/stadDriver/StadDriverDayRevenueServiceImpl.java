package top.rangming.nrv.module.nrv.admin.service.stadDriver;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverDayRevenueDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadDriver.StadDriverDayRevenueMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 驾驶员日营收情况统计 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadDriverDayRevenueServiceImpl implements StadDriverDayRevenueService {

    @Resource
    private StadDriverDayRevenueMapper stadDriverDayRevenueMapper;

    @Override
    public String createStadDriverDayRevenue(StadDriverDayRevenueSaveReqVO createReqVO) {
        // 插入
        StadDriverDayRevenueDO stadDriverDayRevenue = BeanUtils.toBean(createReqVO, StadDriverDayRevenueDO.class);
        stadDriverDayRevenueMapper.insert(stadDriverDayRevenue);
        // 返回联合主键信息
        return stadDriverDayRevenue.getShowDate() + "_" +
                stadDriverDayRevenue.getAddress() + "_" +
                stadDriverDayRevenue.getCompanyId() + "_" +
                stadDriverDayRevenue.getLicenseId();
    }

    @Override
    public void updateStadDriverDayRevenue(StadDriverDayRevenueSaveReqVO updateReqVO) {
        // 校验存在 - 使用联合主键校验
        validateStadDriverDayRevenueExists(updateReqVO.getShowDate(),
                updateReqVO.getAddress(),
                updateReqVO.getCompanyId(),
                updateReqVO.getLicenseId());
        // 更新
        StadDriverDayRevenueDO updateObj = BeanUtils.toBean(updateReqVO, StadDriverDayRevenueDO.class);
        // 使用条件更新而不是 updateById
        LambdaUpdateWrapper<StadDriverDayRevenueDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(StadDriverDayRevenueDO::getShowDate, updateObj.getShowDate())
                .eq(StadDriverDayRevenueDO::getAddress, updateObj.getAddress())
                .eq(StadDriverDayRevenueDO::getCompanyId, updateObj.getCompanyId())
                .eq(StadDriverDayRevenueDO::getLicenseId, updateObj.getLicenseId());
        stadDriverDayRevenueMapper.update(updateObj, updateWrapper);
    }

    @Override
    public void deleteStadDriverDayRevenue(String showDate, String address, String companyId, String licenseId) {
        // 校验存在
        validateStadDriverDayRevenueExists(showDate, address, companyId, licenseId);
        // 删除 - 使用联合主键条件删除
        LambdaQueryWrapper<StadDriverDayRevenueDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StadDriverDayRevenueDO::getShowDate, showDate)
                .eq(StadDriverDayRevenueDO::getAddress, address)
                .eq(StadDriverDayRevenueDO::getCompanyId, companyId)
                .eq(StadDriverDayRevenueDO::getLicenseId, licenseId);
        stadDriverDayRevenueMapper.delete(queryWrapper);
    }

    private void validateStadDriverDayRevenueExists(String showDate, String address, String companyId, String licenseId) {
        LambdaQueryWrapper<StadDriverDayRevenueDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StadDriverDayRevenueDO::getShowDate, showDate)
                .eq(StadDriverDayRevenueDO::getAddress, address)
                .eq(StadDriverDayRevenueDO::getCompanyId, companyId)
                .eq(StadDriverDayRevenueDO::getLicenseId, licenseId);

        if (stadDriverDayRevenueMapper.selectOne(queryWrapper) == null) {
            throw exception(STAD_DRIVER_DAY_REVENUE_NOT_EXISTS);
        }
    }

    @Override
    public StadDriverDayRevenueDO getStadDriverDayRevenue(String showDate, String address, String companyId, String licenseId) {
        LambdaQueryWrapper<StadDriverDayRevenueDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StadDriverDayRevenueDO::getShowDate, showDate)
                .eq(StadDriverDayRevenueDO::getAddress, address)
                .eq(StadDriverDayRevenueDO::getCompanyId, companyId)
                .eq(StadDriverDayRevenueDO::getLicenseId, licenseId);
        return stadDriverDayRevenueMapper.selectOne(queryWrapper);
    }

    @Override
    public PageResult<StadDriverDayRevenueDO> getStadDriverDayRevenuePage(StadDriverDayRevenuePageReqVO pageReqVO) {
        return stadDriverDayRevenueMapper.selectPage(pageReqVO);
    }
}
