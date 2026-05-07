package top.rangming.dt.dt174.service.examine;

import javax.validation.*;
import top.rangming.dt.dt174.controller.admin.examine.vo.ExaminePageReqVO;
import top.rangming.dt.dt174.controller.admin.examine.vo.ExamineSaveReqVO;
import top.rangming.dt.dt174.dal.dataobject.examine.ExamineDO;
import top.rangming.dt.framework.common.pojo.PageResult;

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