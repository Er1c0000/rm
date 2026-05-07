package top.rangming.nrv.module.nrv.admin.service.stadDriver;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverDayRevenueDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 驾驶员日营收情况统计 Service 接口
 *
 * @author adminRm01
 */
public interface StadDriverDayRevenueService {

    /**
     * 创建驾驶员日营收情况统计
     */
    String createStadDriverDayRevenue(StadDriverDayRevenueSaveReqVO createReqVO);

    /**
     * 更新驾驶员日营收情况统计
     */
    void updateStadDriverDayRevenue(StadDriverDayRevenueSaveReqVO updateReqVO);

    /**
     * 删除驾驶员日营收情况统计
     */
    void deleteStadDriverDayRevenue(String showDate, String address, String companyId, String licenseId);

    /**
     * 获得驾驶员日营收情况统计
     */
    StadDriverDayRevenueDO getStadDriverDayRevenue(String showDate, String address, String companyId, String licenseId);

    /**
     * 获得驾驶员日营收情况统计分页
     */
    PageResult<StadDriverDayRevenueDO> getStadDriverDayRevenuePage(StadDriverDayRevenuePageReqVO pageReqVO);
}
