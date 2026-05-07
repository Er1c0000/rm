package top.rangming.dt.module.dt.service.examine;

import java.util.*;
import javax.validation.*;
import top.rangming.dt.module.dt.controller.admin.examine.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.examine.ExamineDO;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.pojo.PageParam;

/**
 * 考核员信息 Service 接口
 *
 * @author KB
 */
public interface ExamineService {

    /**
     * 创建考核员信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createExamine(@Valid ExamineSaveReqVO createReqVO);

    /**
     * 更新考核员信息
     *
     * @param updateReqVO 更新信息
     */
    void updateExamine(@Valid ExamineSaveReqVO updateReqVO);

    /**
     * 删除考核员信息
     *
     * @param id 编号
     */
    void deleteExamine(Integer id);

    /**
     * 获得考核员信息
     *
     * @param id 编号
     * @return 考核员信息
     */
    ExamineDO getExamine(Integer id);

    /**
     * 获得考核员信息分页
     *
     * @param pageReqVO 分页查询
     * @return 考核员信息分页
     */
    PageResult<ExamineDO> getExaminePage(ExaminePageReqVO pageReqVO);

}