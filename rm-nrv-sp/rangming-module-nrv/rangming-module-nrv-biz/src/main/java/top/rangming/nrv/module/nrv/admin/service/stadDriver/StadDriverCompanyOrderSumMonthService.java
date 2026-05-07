package top.rangming.nrv.module.nrv.admin.service.stadDriver;

import java.util.*;
import javax.validation.*;

import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.StadDriverCompanyOrderSumMonthPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.StadDriverCompanyOrderSumMonthSaveReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverCompanyOrderSumMonthDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 以企业维度的驾驶员均运营情况月报 Service 接口
 *
 * @author adminRm01
 */
public interface StadDriverCompanyOrderSumMonthService {

    /**
     * 创建以企业维度的驾驶员均运营情况月报
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStadDriverCompanyOrderSumMonth(@Valid StadDriverCompanyOrderSumMonthSaveReqVO createReqVO);

    /**
     * 更新以企业维度的驾驶员均运营情况月报
     *
     * @param updateReqVO 更新信息
     */
    void updateStadDriverCompanyOrderSumMonth(@Valid StadDriverCompanyOrderSumMonthSaveReqVO updateReqVO);

    /**
     * 删除以企业维度的驾驶员均运营情况月报
     *
     * @param id 编号
     */
    void deleteStadDriverCompanyOrderSumMonth(Long id);

    /**
     * 获得以企业维度的驾驶员均运营情况月报
     *
     * @param id 编号
     * @return 以企业维度的驾驶员均运营情况月报
     */
    StadDriverCompanyOrderSumMonthDO getStadDriverCompanyOrderSumMonth(Long id);

    /**
     * 获得以企业维度的驾驶员均运营情况月报分页
     *
     * @param pageReqVO 分页查询
     * @return 以企业维度的驾驶员均运营情况月报分页
     */
    PageResult<StadDriverCompanyOrderSumMonthDO> getStadDriverCompanyOrderSumMonthPage(StadDriverCompanyOrderSumMonthPageReqVO pageReqVO);

}