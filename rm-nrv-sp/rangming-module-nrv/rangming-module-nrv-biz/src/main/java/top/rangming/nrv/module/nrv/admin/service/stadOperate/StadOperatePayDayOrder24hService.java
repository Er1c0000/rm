package top.rangming.nrv.module.nrv.admin.service.stadOperate;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadOperate.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOperate.StadOperatePayDayOrder24hDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 24小时订单 Service 接口
 *
 * @author adminRm01
 */
public interface StadOperatePayDayOrder24hService {

    /**
     * 创建24小时订单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createStadOperatePayDayOrder24h(@Valid StadOperatePayDayOrder24hSaveReqVO createReqVO);

    /**
     * 更新24小时订单
     *
     * @param updateReqVO 更新信息
     */
    void updateStadOperatePayDayOrder24h(@Valid StadOperatePayDayOrder24hSaveReqVO updateReqVO);

    /**
     * 删除24小时订单
     *
     * @param id 编号
     */
    void deleteStadOperatePayDayOrder24h(Integer id);

    /**
     * 获得24小时订单
     *
     * @param id 编号
     * @return 24小时订单
     */
    StadOperatePayDayOrder24hDO getStadOperatePayDayOrder24h(Integer id);

    /**
     * 获得24小时订单分页
     *
     * @param pageReqVO 分页查询
     * @return 24小时订单分页
     */
    PageResult<StadOperatePayDayOrder24hDO> getStadOperatePayDayOrder24hPage(StadOperatePayDayOrder24hPageReqVO pageReqVO);

}