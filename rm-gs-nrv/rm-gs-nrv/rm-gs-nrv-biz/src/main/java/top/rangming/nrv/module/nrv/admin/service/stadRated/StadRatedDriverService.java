package top.rangming.nrv.module.nrv.admin.service.stadRated;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedDriverDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 驾驶员信誉信息统计 Service 接口
 *
 * @author adminRm01
 */
public interface StadRatedDriverService {

    /**
     * 创建驾驶员信誉信息统计
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStadRatedDriver(@Valid StadRatedDriverSaveReqVO createReqVO);

    /**
     * 更新驾驶员信誉信息统计
     *
     * @param updateReqVO 更新信息
     */
    void updateStadRatedDriver(@Valid StadRatedDriverSaveReqVO updateReqVO);

    /**
     * 删除驾驶员信誉信息统计
     *
     * @param id 编号
     */
    void deleteStadRatedDriver(Long id);

    /**
     * 获得驾驶员信誉信息统计
     *
     * @param id 编号
     * @return 驾驶员信誉信息统计
     */
    StadRatedDriverDO getStadRatedDriver(Long id);

    /**
     * 获得驾驶员信誉信息统计分页
     *
     * @param pageReqVO 分页查询
     * @return 驾驶员信誉信息统计分页
     */
    PageResult<StadRatedDriverDO> getStadRatedDriverPage(StadRatedDriverPageReqVO pageReqVO);

}