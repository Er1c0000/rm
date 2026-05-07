package top.rangming.nrv.module.nrv.admin.service.stadDriver;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverMonthRevenueDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 驾驶员月营收情况统计 Service 接口
 *
 * @author adminRm01
 */
public interface StadDriverMonthRevenueService {

    /**
     * 创建驾驶员月营收情况统计
     */
    String createStadDriverMonthRevenue(StadDriverMonthRevenueSaveReqVO createReqVO);

    /**
     * 更新驾驶员月营收情况统计
     */
    void updateStadDriverMonthRevenue(StadDriverMonthRevenueSaveReqVO updateReqVO);

    /**
     * 删除驾驶员月营收情况统计
     */
    void deleteStadDriverMonthRevenue(String showDate, String address, String companyId, String licenseId);

    /**
     * 获得驾驶员月营收情况统计
     */
    StadDriverMonthRevenueDO getStadDriverMonthRevenue(String showDate, String address, String companyId, String licenseId);

    /**
     * 获得驾驶员月营收情况统计分页
     */
    PageResult<StadDriverMonthRevenueDO> getStadDriverMonthRevenuePage(StadDriverMonthRevenuePageReqVO pageReqVO);
}
