package top.rangming.nrv.module.nrv.admin.service.stadOrder;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOrder.StadOrderOperateDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 营运订单数据统计分析 Service 接口
 *
 * @author adminRm01
 */
public interface StadOrderOperateService {

    /**
     * 创建营运订单数据统计分析
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createStadOrderOperate(@Valid StadOrderOperateSaveReqVO createReqVO);

    /**
     * 更新营运订单数据统计分析
     *
     * @param updateReqVO 更新信息
     */
    void updateStadOrderOperate(@Valid StadOrderOperateSaveReqVO updateReqVO);

    /**
     * 删除营运订单数据统计分析
     *
     * @param id 编号
     */
    void deleteStadOrderOperate(Integer id);

    /**
     * 获得营运订单数据统计分析
     *
     * @param id 编号
     * @return 营运订单数据统计分析
     */
    StadOrderOperateDO getStadOrderOperate(Integer id);

    /**
     * 获得营运订单数据统计分析分页
     *
     * @param pageReqVO 分页查询
     * @return 营运订单数据统计分析分页
     */
    PageResult<StadOrderOperateDO> getStadOrderOperatePage(StadOrderOperatePageReqVO pageReqVO);

}