package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.mapper.DtTeachSubjectReexamMapper;
import com.dtsp.monitor.data.system.pub.domain.DtTeachSubjectReexam;
import com.dtsp.monitor.data.system.pub.service.IDtTeachSubjectReexamService;
import com.dtsp.monitor.base.common.core.text.Convert;

/**
 * 学员阶段培训复核Service业务层处理
 * 
 * @author sh
 * @date 2024-07-13
 */
@Service
public class DtTeachSubjectReexamServiceImpl extends ServiceImpl<DtTeachSubjectReexamMapper, DtTeachSubjectReexam> implements IDtTeachSubjectReexamService
{
    @Autowired
    private DtTeachSubjectReexamMapper dtTeachSubjectReexamMapper;

    /**
     * 查询学员阶段培训复核
     * 
     * @param id 学员阶段培训复核主键
     * @return 学员阶段培训复核
     */
    @Override
    public DtTeachSubjectReexam selectDtTeachSubjectReexamById(Long id)
    {
        return dtTeachSubjectReexamMapper.selectDtTeachSubjectReexamById(id);
    }

    /**
     * 查询学员阶段培训复核列表
     * 
     * @param dtTeachSubjectReexam 学员阶段培训复核
     * @return 学员阶段培训复核
     */
    @Override
    public List<DtTeachSubjectReexam> selectDtTeachSubjectReexamList(DtTeachSubjectReexam dtTeachSubjectReexam)
    {
        return dtTeachSubjectReexamMapper.selectDtTeachSubjectReexamList(dtTeachSubjectReexam);
    }

    /**
     * 新增学员阶段培训复核
     * 
     * @param dtTeachSubjectReexam 学员阶段培训复核
     * @return 结果
     */
    @Override
    public int insertDtTeachSubjectReexam(DtTeachSubjectReexam dtTeachSubjectReexam)
    {
        return dtTeachSubjectReexamMapper.insertDtTeachSubjectReexam(dtTeachSubjectReexam);
    }

    /**
     * 修改学员阶段培训复核
     * 
     * @param dtTeachSubjectReexam 学员阶段培训复核
     * @return 结果
     */
    @Override
    public int updateDtTeachSubjectReexam(DtTeachSubjectReexam dtTeachSubjectReexam)
    {
        return dtTeachSubjectReexamMapper.updateDtTeachSubjectReexam(dtTeachSubjectReexam);
    }

    /**
     * 批量删除学员阶段培训复核
     * 
     * @param ids 需要删除的学员阶段培训复核主键
     * @return 结果
     */
    @Override
    public int deleteDtTeachSubjectReexamByIds(String ids)
    {
        return dtTeachSubjectReexamMapper.deleteDtTeachSubjectReexamByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除学员阶段培训复核信息
     * 
     * @param id 学员阶段培训复核主键
     * @return 结果
     */
    @Override
    public int deleteDtTeachSubjectReexamById(Long id)
    {
        return dtTeachSubjectReexamMapper.deleteDtTeachSubjectReexamById(id);
    }
}
