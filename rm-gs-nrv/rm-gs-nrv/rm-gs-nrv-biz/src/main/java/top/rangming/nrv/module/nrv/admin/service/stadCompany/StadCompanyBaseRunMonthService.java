package top.rangming.nrv.module.nrv.admin.service.stadCompany;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadCompany.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadCompany.StadCompanyBaseRunMonthDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 平台基本运行情况月 Service 接口
 *
 * @author adminRm01
 */
public interface StadCompanyBaseRunMonthService {

    /**
     * 创建平台基本运行情况月
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStadCompanyBaseRunMonth(@Valid StadCompanyBaseRunMonthSaveReqVO createReqVO);

    /**
     * 更新平台基本运行情况月
     *
     * @param updateReqVO 更新信息
     */
    void updateStadCompanyBaseRunMonth(@Valid StadCompanyBaseRunMonthSaveReqVO updateReqVO);

    /**
     * 删除平台基本运行情况月
     *
     * @param id 编号
     */
    void deleteStadCompanyBaseRunMonth(Long id);

    /**
     * 获得平台基本运行情况月
     *
     * @param id 编号
     * @return 平台基本运行情况月
     */
    StadCompanyBaseRunMonthDO getStadCompanyBaseRunMonth(Long id);

    /**
     * 获得平台基本运行情况月分页
     *
     * @param pageReqVO 分页查询
     * @return 平台基本运行情况月分页
     */
    PageResult<StadCompanyBaseRunMonthDO> getStadCompanyBaseRunMonthPage(StadCompanyBaseRunMonthPageReqVO pageReqVO);

}