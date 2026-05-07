package top.rangming.nrv.module.nrv.admin.service.stadDriver;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverRankMiddleDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 从业人员月排名中间处理 Service 接口
 *
 * @author adminRm01
 */
public interface StadDriverRankMiddleService {

    /**
     * 创建从业人员月排名中间处理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createStadDriverRankMiddle(@Valid StadDriverRankMiddleSaveReqVO createReqVO);

    /**
     * 更新从业人员月排名中间处理
     *
     * @param updateReqVO 更新信息
     */
    void updateStadDriverRankMiddle(@Valid StadDriverRankMiddleSaveReqVO updateReqVO);

    /**
     * 删除从业人员月排名中间处理
     *
     * @param id 编号
     */
    void deleteStadDriverRankMiddle(Integer id);

    /**
     * 获得从业人员月排名中间处理
     *
     * @param id 编号
     * @return 从业人员月排名中间处理
     */
    StadDriverRankMiddleDO getStadDriverRankMiddle(Integer id);

    /**
     * 获得从业人员月排名中间处理分页
     *
     * @param pageReqVO 分页查询
     * @return 从业人员月排名中间处理分页
     */
    PageResult<StadDriverRankMiddleDO> getStadDriverRankMiddlePage(StadDriverRankMiddlePageReqVO pageReqVO);

}