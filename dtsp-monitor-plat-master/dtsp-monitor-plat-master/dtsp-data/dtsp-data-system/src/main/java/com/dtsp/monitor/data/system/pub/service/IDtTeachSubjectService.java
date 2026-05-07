package com.dtsp.monitor.data.system.pub.service;

import java.net.URISyntaxException;
import java.util.List;

import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachSubjectQuery;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachSubjectResponse;
import com.dtsp.monitor.data.system.pub.domain.DtTeachRecorddtl;
import com.dtsp.monitor.data.system.pub.domain.DtTeachSubject;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 学员阶段培训Service接口
 * 
 * @author sh
 * @date 2024-07-13
 */
public interface IDtTeachSubjectService extends IService<DtTeachSubject>
{
    /**
     * 查询学员阶段培训
     * 
     * @param id 学员阶段培训主键
     * @return 学员阶段培训
     */
    public DtTeachSubject selectDtTeachSubjectById(Long id);

    /**
     * 查询学员阶段培训列表
     * 
     * @param dtTeachSubject 学员阶段培训
     * @return 学员阶段培训集合
     */
    public List<DtTeachSubject> selectDtTeachSubjectList(DtTeachSubject dtTeachSubject);

    /**
     * 新增学员阶段培训
     * 
     * @param dtTeachSubject 学员阶段培训
     * @return 结果
     */
    public int insertDtTeachSubject(DtTeachSubject dtTeachSubject);

    /**
     * 修改学员阶段培训
     * 
     * @param dtTeachSubject 学员阶段培训
     * @return 结果
     */
    public int updateDtTeachSubject(DtTeachSubject dtTeachSubject);

    /**
     * 批量删除学员阶段培训
     * 
     * @param ids 需要删除的学员阶段培训主键集合
     * @return 结果
     */
    public int deleteDtTeachSubjectByIds(String ids);

    /**
     * 删除学员阶段培训信息
     * 
     * @param id 学员阶段培训主键
     * @return 结果
     */
    public int deleteDtTeachSubjectById(Long id);

    DtTeachSubject  queryTeachSubject(String stunum,Integer subject);


    int changeCheckStatus(String ids, Integer checkStatus, String reason);

    /**
     * 查询学员阶段培训列表
     *
     * @param dtTeachSubject 学员阶段培训
     * @return 学员阶段培训集合
     */
    public List<DtTeachSubjectResponse> selectTeachSubjectList(DtTeachSubjectQuery dtTeachSubject);
    /**
     * 系统自动处理阶段日志
     *
     * @param subject
     */
    void executeTeachSubject(DtTeachSubject subject);

}
