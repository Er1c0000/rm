package top.rangming.nrv.module.nrv.admin.service.stadRated;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedPassengerDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 乘客评价信息 Service 接口
 *
 * @author adminRm01
 */
public interface StadRatedPassengerService {

    /**
     * 创建乘客评价信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStadRatedPassenger(@Valid StadRatedPassengerSaveReqVO createReqVO);

    /**
     * 更新乘客评价信息
     *
     * @param updateReqVO 更新信息
     */
    void updateStadRatedPassenger(@Valid StadRatedPassengerSaveReqVO updateReqVO);

    /**
     * 删除乘客评价信息
     *
     * @param id 编号
     */
    void deleteStadRatedPassenger(Long id);

    /**
     * 获得乘客评价信息
     *
     * @param id 编号
     * @return 乘客评价信息
     */
    StadRatedPassengerDO getStadRatedPassenger(Long id);

    /**
     * 获得乘客评价信息分页
     *
     * @param pageReqVO 分页查询
     * @return 乘客评价信息分页
     */
    PageResult<StadRatedPassengerDO> getStadRatedPassengerPage(StadRatedPassengerPageReqVO pageReqVO);

}