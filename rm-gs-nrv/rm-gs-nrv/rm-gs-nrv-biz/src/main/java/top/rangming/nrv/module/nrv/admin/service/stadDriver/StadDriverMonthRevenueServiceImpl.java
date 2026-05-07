package top.rangming.nrv.module.nrv.admin.service.stadDriver;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverMonthRevenueDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadDriver.StadDriverMonthRevenueMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 驾驶员月营收情况统计 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadDriverMonthRevenueServiceImpl implements StadDriverMonthRevenueService {

    @Resource
    private StadDriverMonthRevenueMapper stadDriverMonthRevenueMapper;

    @Override
    public String createStadDriverMonthRevenue(StadDriverMonthRevenueSaveReqVO createReqVO) {
        // 插入
        StadDriverMonthRevenueDO stadDriverMonthRevenue = BeanUtils.toBean(createReqVO, StadDriverMonthRevenueDO.class);
        stadDriverMonthRevenueMapper.insert(stadDriverMonthRevenue);
        // 返回联合主键信息
        return stadDriverMonthRevenue.getShowDate() + "_" +
                stadDriverMonthRevenue.getAddress() + "_" +
                stadDriverMonthRevenue.getCompanyId() + "_" +
                stadDriverMonthRevenue.getLicenseId();
    }

    @Override
    public void updateStadDriverMonthRevenue(StadDriverMonthRevenueSaveReqVO updateReqVO) {
        // 校验存在 - 使用联合主键校验
        validateStadDriverMonthRevenueExists(updateReqVO.getShowDate(),
                updateReqVO.getAddress(),
                updateReqVO.getCompanyId(),
                updateReqVO.getLicenseId());
        // 更新
        StadDriverMonthRevenueDO updateObj = BeanUtils.toBean(updateReqVO, StadDriverMonthRevenueDO.class);
        // 使用条件更新而不是 updateById
        LambdaUpdateWrapper<StadDriverMonthRevenueDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(StadDriverMonthRevenueDO::getShowDate, updateObj.getShowDate())
                .eq(StadDriverMonthRevenueDO::getAddress, updateObj.getAddress())
                .eq(StadDriverMonthRevenueDO::getCompanyId, updateObj.getCompanyId())
                .eq(StadDriverMonthRevenueDO::getLicenseId, updateObj.getLicenseId());
        stadDriverMonthRevenueMapper.update(updateObj, updateWrapper);
    }

    @Override
    public void deleteStadDriverMonthRevenue(String showDate, String address, String companyId, String licenseId) {
        // 校验存在
        validateStadDriverMonthRevenueExists(showDate, address, companyId, licenseId);
        // 删除 - 使用联合主键条件删除
        LambdaQueryWrapper<StadDriverMonthRevenueDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StadDriverMonthRevenueDO::getShowDate, showDate)
                .eq(StadDriverMonthRevenueDO::getAddress, address)
                .eq(StadDriverMonthRevenueDO::getCompanyId, companyId)
                .eq(StadDriverMonthRevenueDO::getLicenseId, licenseId);
        stadDriverMonthRevenueMapper.delete(queryWrapper);
    }

    private void validateStadDriverMonthRevenueExists(String showDate, String address, String companyId, String licenseId) {
        LambdaQueryWrapper<StadDriverMonthRevenueDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StadDriverMonthRevenueDO::getShowDate, showDate)
                .eq(StadDriverMonthRevenueDO::getAddress, address)
                .eq(StadDriverMonthRevenueDO::getCompanyId, companyId)
                .eq(StadDriverMonthRevenueDO::getLicenseId, licenseId);

        if (stadDriverMonthRevenueMapper.selectOne(queryWrapper) == null) {
            throw exception(STAD_DRIVER_MONTH_REVENUE_NOT_EXISTS);
        }
    }

    @Override
    public StadDriverMonthRevenueDO getStadDriverMonthRevenue(String showDate, String address, String companyId, String licenseId) {
        LambdaQueryWrapper<StadDriverMonthRevenueDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StadDriverMonthRevenueDO::getShowDate, showDate)
                .eq(StadDriverMonthRevenueDO::getAddress, address)
                .eq(StadDriverMonthRevenueDO::getCompanyId, companyId)
                .eq(StadDriverMonthRevenueDO::getLicenseId, licenseId);
        return stadDriverMonthRevenueMapper.selectOne(queryWrapper);
    }

    @Override
    public PageResult<StadDriverMonthRevenueDO> getStadDriverMonthRevenuePage(StadDriverMonthRevenuePageReqVO pageReqVO) {
        return stadDriverMonthRevenueMapper.selectPage(pageReqVO);
    }
}
