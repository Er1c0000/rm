package top.rangming.nrv.module.nrv.admin.service.contrast;

import java.util.*;
import javax.validation.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.DriverCompareResultDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 司机信息比对结果 Service 接口
 *
 * @author adminRm01
 */
public interface DriverCompareResultService {

    /**
     * 创建司机信息比对结果
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDriverCompareResult(@Valid DriverCompareResultSaveReqVO createReqVO);

    /**
     * 更新司机信息比对结果
     *
     * @param updateReqVO 更新信息
     */
    void updateDriverCompareResult(@Valid DriverCompareResultSaveReqVO updateReqVO);

    /**
     * 删除司机信息比对结果
     *
     * @param id 编号
     */
    void deleteDriverCompareResult(Long id);

    /**
     * 获得司机信息比对结果
     *
     * @param id 编号
     * @return 司机信息比对结果
     */
    DriverCompareResultDO getDriverCompareResult(Long id) throws JsonProcessingException;

    DriverCompareResultDO getDriverCompareResultByNo(String driverId);
    /**
     * 获得司机信息比对结果分页
     *
     * @param pageReqVO 分页查询
     * @return 司机信息比对结果分页
     */
    PageResult<DriverCompareResultDO> getDriverCompareResultPage(DriverCompareResultPageReqVO pageReqVO);


    List<Map<String, Object>> groupByAreaCount();

    Long createOrUpdateResult(DriverCompareResultSaveReqVO createReqVO);
}