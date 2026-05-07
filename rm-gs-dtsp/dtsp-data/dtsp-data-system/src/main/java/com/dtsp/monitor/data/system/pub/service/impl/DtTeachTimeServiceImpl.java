package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.List;

import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachTimeResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.mapper.DtTeachTimeMapper;
import com.dtsp.monitor.data.system.pub.domain.DtTeachTime;
import com.dtsp.monitor.data.system.pub.service.IDtTeachTimeService;
import com.dtsp.monitor.base.common.core.text.Convert;

/**
 * 学员教学日志学时记录Service业务层处理
 *
 * @author sh
 * @date 2024-07-13
 */
@Service
public class DtTeachTimeServiceImpl extends ServiceImpl<DtTeachTimeMapper, DtTeachTime> implements IDtTeachTimeService {
    @Autowired
    private DtTeachTimeMapper dtTeachTimeMapper;

    /**
     * 查询学员教学日志学时记录
     *
     * @param id 学员教学日志学时记录主键
     * @return 学员教学日志学时记录
     */
    @Override
    public DtTeachTime selectDtTeachTimeById(Long id) {
        return dtTeachTimeMapper.selectDtTeachTimeById(id);
    }

    /**
     * 查询学员教学日志学时记录列表
     *
     * @param dtTeachTime 学员教学日志学时记录
     * @return 学员教学日志学时记录
     */
    @Override
    public List<DtTeachTime> selectDtTeachTimeList(DtTeachTime dtTeachTime) {
        return dtTeachTimeMapper.selectDtTeachTimeList(dtTeachTime);
    }

    /**
     * 新增学员教学日志学时记录
     *
     * @param dtTeachTime 学员教学日志学时记录
     * @return 结果
     */
    @Override
    public int insertDtTeachTime(DtTeachTime dtTeachTime) {
        return dtTeachTimeMapper.insertDtTeachTime(dtTeachTime);
    }

    /**
     * 修改学员教学日志学时记录
     *
     * @param dtTeachTime 学员教学日志学时记录
     * @return 结果
     */
    @Override
    public int updateDtTeachTime(DtTeachTime dtTeachTime) {
        return dtTeachTimeMapper.updateDtTeachTime(dtTeachTime);
    }

    /**
     * 批量删除学员教学日志学时记录
     *
     * @param ids 需要删除的学员教学日志学时记录主键
     * @return 结果
     */
    @Override
    public int deleteDtTeachTimeByIds(String ids) {
        return dtTeachTimeMapper.deleteDtTeachTimeByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除学员教学日志学时记录信息
     *
     * @param id 学员教学日志学时记录主键
     * @return 结果
     */
    @Override
    public int deleteDtTeachTimeById(Long id) {
        return dtTeachTimeMapper.deleteDtTeachTimeById(id);
    }

    @Override
    public List<DtTeachTimeResponse> selectTeachTimeList(String classId) {
        return dtTeachTimeMapper.selectTeachTimeList(classId);
    }
}
