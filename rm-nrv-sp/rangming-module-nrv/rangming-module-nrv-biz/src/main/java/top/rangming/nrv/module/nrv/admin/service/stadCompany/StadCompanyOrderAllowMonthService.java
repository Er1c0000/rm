package top.rangming.nrv.module.nrv.admin.service.stadCompany;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadCompany.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadCompany.StadCompanyOrderAllowMonthDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 订单许可情况月报 Service 接口
 *
 * @author adminRm01
 */
public interface StadCompanyOrderAllowMonthService {

    /**
     * 创建订单许可情况月报
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStadCompanyOrderAllowMonth(@Valid StadCompanyOrderAllowMonthSaveReqVO createReqVO);

    /**
     * 更新订单许可情况月报
     *
     * @param updateReqVO 更新信息
     */
    void updateStadCompanyOrderAllowMonth(@Valid StadCompanyOrderAllowMonthSaveReqVO updateReqVO);

    /**
     * 删除订单许可情况月报
     *
     * @param id 编号
     */
    void deleteStadCompanyOrderAllowMonth(Long id);

    /**
     * 获得订单许可情况月报
     *
     * @param id 编号
     * @return 订单许可情况月报
     */
    StadCompanyOrderAllowMonthDO getStadCompanyOrderAllowMonth(Long id);

    /**
     * 获得订单许可情况月报分页
     *
     * @param pageReqVO 分页查询
     * @return 订单许可情况月报分页
     */
    PageResult<StadCompanyOrderAllowMonthDO> getStadCompanyOrderAllowMonthPage(StadCompanyOrderAllowMonthPageReqVO pageReqVO);

}