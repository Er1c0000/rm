package top.rangming.nrv.module.nrv.admin.service.stadAdl;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadAdl.StadAdlDriverYearDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 行政审批驾驶员年龄汇总 Service 接口
 *
 * @author adminRm01
 */
public interface StadAdlDriverYearService {

    /**
     * 创建行政审批驾驶员年龄汇总
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createStadAdlDriverYear(@Valid StadAdlDriverYearSaveReqVO createReqVO);

    /**
     * 更新行政审批驾驶员年龄汇总
     *
     * @param updateReqVO 更新信息
     */
    void updateStadAdlDriverYear(@Valid StadAdlDriverYearSaveReqVO updateReqVO);

    /**
     * 删除行政审批驾驶员年龄汇总
     *
     * @param id 编号
     */
    void deleteStadAdlDriverYear(Integer id);

    /**
     * 获得行政审批驾驶员年龄汇总
     *
     * @param id 编号
     * @return 行政审批驾驶员年龄汇总
     */
    StadAdlDriverYearDO getStadAdlDriverYear(Integer id);

    /**
     * 获得行政审批驾驶员年龄汇总分页
     *
     * @param pageReqVO 分页查询
     * @return 行政审批驾驶员年龄汇总分页
     */
    PageResult<StadAdlDriverYearDO> getStadAdlDriverYearPage(StadAdlDriverYearPageReqVO pageReqVO);

}