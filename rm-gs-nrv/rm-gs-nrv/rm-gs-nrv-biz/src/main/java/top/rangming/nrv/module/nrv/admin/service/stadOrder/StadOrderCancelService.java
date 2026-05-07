package top.rangming.nrv.module.nrv.admin.service.stadOrder;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOrder.StadOrderCancelDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 删除订单统计 Service 接口
 *
 * @author adminRm01
 */
public interface StadOrderCancelService {

    /**
     * 创建删除订单统计
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStadOrderCancel(@Valid StadOrderCancelSaveReqVO createReqVO);

    /**
     * 更新删除订单统计
     *
     * @param updateReqVO 更新信息
     */
    void updateStadOrderCancel(@Valid StadOrderCancelSaveReqVO updateReqVO);

    /**
     * 删除删除订单统计
     *
     * @param id 编号
     */
    void deleteStadOrderCancel(Long id);

    /**
     * 获得删除订单统计
     *
     * @param id 编号
     * @return 删除订单统计
     */
    StadOrderCancelDO getStadOrderCancel(Long id);

    /**
     * 获得删除订单统计分页
     *
     * @param pageReqVO 分页查询
     * @return 删除订单统计分页
     */
    PageResult<StadOrderCancelDO> getStadOrderCancelPage(StadOrderCancelPageReqVO pageReqVO);

}