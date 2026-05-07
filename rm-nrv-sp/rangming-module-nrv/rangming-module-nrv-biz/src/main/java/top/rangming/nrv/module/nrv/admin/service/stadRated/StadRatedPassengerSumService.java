package top.rangming.nrv.module.nrv.admin.service.stadRated;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedPassengerSumDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 乘客服务满意度统计 Service 接口
 *
 * @author adminRm01
 */
public interface StadRatedPassengerSumService {

    /**
     * 创建乘客服务满意度统计
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStadRatedPassengerSum(@Valid StadRatedPassengerSumSaveReqVO createReqVO);

    /**
     * 更新乘客服务满意度统计
     *
     * @param updateReqVO 更新信息
     */
    void updateStadRatedPassengerSum(@Valid StadRatedPassengerSumSaveReqVO updateReqVO);

    /**
     * 删除乘客服务满意度统计
     *
     * @param id 编号
     */
    void deleteStadRatedPassengerSum(Long id);

    /**
     * 获得乘客服务满意度统计
     *
     * @param id 编号
     * @return 乘客服务满意度统计
     */
    StadRatedPassengerSumDO getStadRatedPassengerSum(Long id);

    /**
     * 获得乘客服务满意度统计分页
     *
     * @param pageReqVO 分页查询
     * @return 乘客服务满意度统计分页
     */
    PageResult<StadRatedPassengerSumDO> getStadRatedPassengerSumPage(StadRatedPassengerSumPageReqVO pageReqVO);

}