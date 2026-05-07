package com.dtsp.monitor.data.system.pub.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.domain.DtStudentExam;
import com.dtsp.monitor.data.system.pub.mapper.DtStudentExamMapper;
import com.dtsp.monitor.data.system.pub.service.IDtStudentExamService;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 学员考试成绩Service业务层处理
 * 
 * @author sh
 * @date 2024-09-25
 */
@Service
public class DtStudentExamServiceImpl extends ServiceImpl<DtStudentExamMapper, DtStudentExam> implements IDtStudentExamService
{
    @Autowired
    private DtStudentExamMapper dtStudentExamMapper;

    /**
     * 查询学员考试成绩
     * 
     * @param id 学员考试成绩主键
     * @return 学员考试成绩
     */
    @Override
    public DtStudentExam selectDtStudentExamById(Long id)
    {
        return dtStudentExamMapper.selectDtStudentExamById(id);
    }

    /**
     * 查询学员考试成绩列表
     * 
     * @param dtStudentExam 学员考试成绩
     * @return 学员考试成绩
     */
    @Override
    public List<DtStudentExam> selectDtStudentExamList(DtStudentExam dtStudentExam)
    {
        List<DtStudentExam> list = dtStudentExamMapper.selectDtStudentExamList(dtStudentExam);
        if (CollectionUtils.isNotEmpty(list)) {
            //转换时间格式
            list.forEach(st -> {
                    if (StrUtil.isNotEmpty(st.getIdcard())) {
                            int length = st.getIdcard().length();
                            String temp1 = st.getIdcard().substring(0, 6);
                            String temp2 = "********";
                            String temp3 = st.getIdcard().substring(length - 3, length);
                            st.setIdcard(temp1 + temp2 + temp3);
                        }
                    }
            );
        }
        return list;
    }

    /**
     * 新增学员考试成绩
     * 
     * @param dtStudentExam 学员考试成绩
     * @return 结果
     */
    @Override
    public int insertDtStudentExam(DtStudentExam dtStudentExam)
    {
        return dtStudentExamMapper.insertDtStudentExam(dtStudentExam);
    }

    /**
     * 修改学员考试成绩
     * 
     * @param dtStudentExam 学员考试成绩
     * @return 结果
     */
    @Override
    public int updateDtStudentExam(DtStudentExam dtStudentExam)
    {
        return dtStudentExamMapper.updateDtStudentExam(dtStudentExam);
    }

    /**
     * 批量删除学员考试成绩
     * 
     * @param ids 需要删除的学员考试成绩主键
     * @return 结果
     */
    @Override
    public int deleteDtStudentExamByIds(String ids)
    {
        return dtStudentExamMapper.deleteDtStudentExamByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除学员考试成绩信息
     * 
     * @param id 学员考试成绩主键
     * @return 结果
     */
    @Override
    public int deleteDtStudentExamById(Long id)
    {
        return dtStudentExamMapper.deleteDtStudentExamById(id);
    }
}
