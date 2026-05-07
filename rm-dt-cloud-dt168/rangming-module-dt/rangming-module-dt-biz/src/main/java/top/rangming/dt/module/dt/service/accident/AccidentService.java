package top.rangming.dt.module.dt.service.accident;

import java.util.*;
import javax.validation.*;
import top.rangming.dt.module.dt.controller.admin.accident.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.accident.AccidentDO;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.pojo.PageParam;

/**
 * 交通违法和事故 Service 接口
 *
 * @author adminRm01
 */
public interface AccidentService {

    /**
     * 创建交通违法和事故
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createAccident(@Valid AccidentSaveReqVO createReqVO);

    /**
     * 更新交通违法和事故
     *
     * @param updateReqVO 更新信息
     */
    void updateAccident(@Valid AccidentSaveReqVO updateReqVO);

    /**
     * 删除交通违法和事故
     *
     * @param id 编号
     */
    void deleteAccident(Integer id);

    /**
     * 获得交通违法和事故
     *
     * @param id 编号
     * @return 交通违法和事故
     */
    AccidentDO getAccident(Integer id);

    /**
     * 获得交通违法和事故分页
     *
     * @param pageReqVO 分页查询
     * @return 交通违法和事故分页
     */
    PageResult<AccidentDO> getAccidentPage(AccidentPageReqVO pageReqVO);

    AccidentRateStatRespVO queryAccidentRates(AccidentRateQueryReqVO queryReqVO);

}