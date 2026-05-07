package top.rangming.nrv.module.nrv.admin.service.stadDriver;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverOrderSumMonthDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 驾驶员均运营情况月报 Service 接口
 *
 * @author adminRm01
 */
public interface StadDriverOrderSumMonthService {

    /**
     * 创建驾驶员均运营情况月报
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStadDriverOrderSumMonth(@Valid StadDriverOrderSumMonthSaveReqVO createReqVO);

    /**
     * 更新驾驶员均运营情况月报
     *
     * @param updateReqVO 更新信息
     */
    void updateStadDriverOrderSumMonth(@Valid StadDriverOrderSumMonthSaveReqVO updateReqVO);

    /**
     * 删除驾驶员均运营情况月报
     *
     * @param id 编号
     */
    void deleteStadDriverOrderSumMonth(Long id);

    /**
     * 获得驾驶员均运营情况月报
     *
     * @param id 编号
     * @return 驾驶员均运营情况月报
     */
    StadDriverOrderSumMonthDO getStadDriverOrderSumMonth(Long id);

    /**
     * 获得驾驶员均运营情况月报分页
     *
     * @param pageReqVO 分页查询
     * @return 驾驶员均运营情况月报分页
     */
    PageResult<StadDriverOrderSumMonthDO> getStadDriverOrderSumMonthPage(StadDriverOrderSumMonthPageReqVO pageReqVO);

}