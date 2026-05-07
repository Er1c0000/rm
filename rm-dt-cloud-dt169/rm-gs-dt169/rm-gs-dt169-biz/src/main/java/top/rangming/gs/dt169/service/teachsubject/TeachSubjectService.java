package top.rangming.gs.dt169.service.teachsubject;

import javax.validation.*;
import top.rangming.gs.dt169.controller.admin.teachsubject.vo.TeachSubjectPageReqVO;
import top.rangming.gs.dt169.controller.admin.teachsubject.vo.TeachSubjectSaveReqVO;
import top.rangming.gs.dt169.dal.dataobject.teachsubject.TeachSubjectDO;
import top.rangming.gs.framework.common.pojo.PageResult;

/**
 * 学员阶段培训 Service 接口
 *
 * @author 廖渝阳
 */
public interface TeachSubjectService {

    /**
     * 创建学员阶段培训
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createTeachSubject(@Valid TeachSubjectSaveReqVO createReqVO);

    /**
     * 更新学员阶段培训
     *
     * @param updateReqVO 更新信息
     */
    void updateTeachSubject(@Valid TeachSubjectSaveReqVO updateReqVO);

    /**
     * 删除学员阶段培训
     *
     * @param id 编号
     */
    void deleteTeachSubject(Integer id);

    /**
     * 获得学员阶段培训
     *
     * @param id 编号
     * @return 学员阶段培训
     */
    TeachSubjectDO getTeachSubject(Integer id);

    /**
     * 获得学员阶段培训分页
     *
     * @param pageReqVO 分页查询
     * @return 学员阶段培训分页
     */
    PageResult<TeachSubjectDO> getTeachSubjectPage(TeachSubjectPageReqVO pageReqVO);

}