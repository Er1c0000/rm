package top.rangming.nrv.module.nrv.admin.service.stadRated;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedDriverPunishDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 驾驶员处罚信息统计 Service 接口
 *
 * @author adminRm01
 */
public interface StadRatedDriverPunishService {

    /**
     * 创建驾驶员处罚信息统计
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStadRatedDriverPunish(@Valid StadRatedDriverPunishSaveReqVO createReqVO);

    /**
     * 更新驾驶员处罚信息统计
     *
     * @param updateReqVO 更新信息
     */
    void updateStadRatedDriverPunish(@Valid StadRatedDriverPunishSaveReqVO updateReqVO);

    /**
     * 删除驾驶员处罚信息统计
     *
     * @param id 编号
     */
    void deleteStadRatedDriverPunish(Long id);

    /**
     * 获得驾驶员处罚信息统计
     *
     * @param id 编号
     * @return 驾驶员处罚信息统计
     */
    StadRatedDriverPunishDO getStadRatedDriverPunish(Long id);

    /**
     * 获得驾驶员处罚信息统计分页
     *
     * @param pageReqVO 分页查询
     * @return 驾驶员处罚信息统计分页
     */
    PageResult<StadRatedDriverPunishDO> getStadRatedDriverPunishPage(StadRatedDriverPunishPageReqVO pageReqVO);

}