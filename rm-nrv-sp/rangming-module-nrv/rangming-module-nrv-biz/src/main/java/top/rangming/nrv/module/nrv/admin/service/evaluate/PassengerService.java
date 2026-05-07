package top.rangming.nrv.module.nrv.admin.service.evaluate;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.module.nrv.admin.controller.admin.evaluate.vo.PassengerPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.evaluate.vo.PassengerSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.evaluate.PassengerDO;

/**
 * 乘客评价信息 Service 接口
 *
 * @author rena
 */
public interface PassengerService {

    /**
     * 创建乘客评价信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPassenger(@Valid PassengerSaveReqVO createReqVO);

    /**
     * 更新乘客评价信息
     *
     * @param updateReqVO 更新信息
     */
    void updatePassenger(@Valid PassengerSaveReqVO updateReqVO);

    /**
     * 删除乘客评价信息
     *
     * @param id 编号
     */
    void deletePassenger(Long id);

    /**
     * 获得乘客评价信息
     *
     * @param id 编号
     * @return 乘客评价信息
     */
    PassengerDO getPassenger(Long id);

    /**
     * 获得乘客评价信息分页
     *
     * @param pageReqVO 分页查询
     * @return 乘客评价信息分页
     */
    PageResult<PassengerDO> getPassengerPage(PassengerPageReqVO pageReqVO);

}