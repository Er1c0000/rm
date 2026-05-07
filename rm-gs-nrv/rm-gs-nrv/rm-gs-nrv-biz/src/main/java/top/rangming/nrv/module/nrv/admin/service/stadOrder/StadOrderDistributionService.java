package top.rangming.nrv.module.nrv.admin.service.stadOrder;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOrder.StadOrderDistributionDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 订单和时长维度统计 Service 接口
 *
 * @author adminRm01
 */
public interface StadOrderDistributionService {

    /**
     * 创建订单和时长维度统计
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createStadOrderDistribution(@Valid StadOrderDistributionSaveReqVO createReqVO);

    /**
     * 更新订单和时长维度统计
     *
     * @param updateReqVO 更新信息
     */
    void updateStadOrderDistribution(@Valid StadOrderDistributionSaveReqVO updateReqVO);

    /**
     * 删除订单和时长维度统计
     *
     * @param id 编号
     */
    void deleteStadOrderDistribution(Integer id);

    /**
     * 获得订单和时长维度统计
     *
     * @param id 编号
     * @return 订单和时长维度统计
     */
    StadOrderDistributionDO getStadOrderDistribution(Integer id);

    /**
     * 获得订单和时长维度统计分页
     *
     * @param pageReqVO 分页查询
     * @return 订单和时长维度统计分页
     */
    PageResult<StadOrderDistributionDO> getStadOrderDistributionPage(StadOrderDistributionPageReqVO pageReqVO);

}