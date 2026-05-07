package top.rangming.gs.dttrr.service.impl;

import java.util.List;

import cn.hutool.core.convert.Convert;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import top.rangming.gs.dttrr.dal.dataobject.DtTeachRecord;
import top.rangming.gs.dttrr.dal.mysql.DtTeachRecordMapper;
import top.rangming.gs.dttrr.service.IDtPlatConfigTimeChecksService;
import top.rangming.gs.dttrr.service.IDtTeachRecordService;
import top.rangming.gs.dttrr.util.DateUtils;
import top.rangming.gs.dttrr.util.StringUtils;
import top.rangming.gs.dttrr.vo.student.DtTeachRecordQuery;
import top.rangming.gs.dttrr.vo.student.DtTeachRecordResponse;


/**
 * 学员电子教学日志Service业务层处理
 *
 * @author sh
 * @date 2024-07-13
 */
@Service
public class DtTeachRecordServiceImpl extends ServiceImpl<DtTeachRecordMapper, DtTeachRecord> implements IDtTeachRecordService {
    @Autowired
    private DtTeachRecordMapper dtTeachRecordMapper;

    @Autowired
    private IDtPlatConfigTimeChecksService platConfigTimeChecksService;

    /**
     * 查询学员电子教学日志
     *
     * @param id 学员电子教学日志主键
     * @return 学员电子教学日志
     */
    @Override
    public DtTeachRecord selectDtTeachRecordById(Long id) {
        return dtTeachRecordMapper.selectDtTeachRecordById(id);
    }

    /**
     * 查询学员电子教学日志列表
     *
     * @param dtTeachRecord 学员电子教学日志
     * @return 学员电子教学日志
     */
    @Override
    public List<DtTeachRecord> selectDtTeachRecordList(DtTeachRecord dtTeachRecord) {
        return dtTeachRecordMapper.selectDtTeachRecordList(dtTeachRecord);
    }

    /**
     * 新增学员电子教学日志
     *
     * @param dtTeachRecord 学员电子教学日志
     * @return 结果
     */
    @Override
    public int insertDtTeachRecord(DtTeachRecord dtTeachRecord) {
        return dtTeachRecordMapper.insertDtTeachRecord(dtTeachRecord);
    }

    /**
     * 修改学员电子教学日志
     *
     * @param dtTeachRecord 学员电子教学日志
     * @return 结果
     */
    @Override
    public int updateDtTeachRecord(DtTeachRecord dtTeachRecord) {
        return dtTeachRecordMapper.updateDtTeachRecord(dtTeachRecord);
    }

    /**
     * 批量删除学员电子教学日志
     *
     * @param ids 需要删除的学员电子教学日志主键
     * @return 结果
     */
    @Override
    public int deleteDtTeachRecordByIds(String ids) {
        return dtTeachRecordMapper.deleteDtTeachRecordByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除学员电子教学日志信息
     *
     * @param id 学员电子教学日志主键
     * @return 结果
     */
    @Override
    public int deleteDtTeachRecordById(Long id) {
        return dtTeachRecordMapper.deleteDtTeachRecordById(id);
    }

    @Override
    public DtTeachRecord selectDtTeachRecord(String inscode, String stunum, Integer subjectid) {
        DtTeachRecordQuery query = new DtTeachRecordQuery();
        query.setSubjectid(subjectid);
        query.setStunum(stunum);
        return dtTeachRecordMapper.selectDtTeachRecord(query);
    }

    @Override
    public List<DtTeachRecordResponse> selectTeachRecordList(DtTeachRecordQuery dtTeachRecord) {
        List<DtTeachRecordResponse> list = dtTeachRecordMapper.selectTeachRecordList(dtTeachRecord);
        String configValue = platConfigTimeChecksService.getValueByCode("time_class_long");
        Integer gap = Integer.valueOf(configValue);
        if (StringUtils.isNotEmpty(list)) {
            list.forEach(red -> {
                        red.setsTotalTime(DateUtils.convertDateTime(red.getTotalTime(), gap));
                        red.setsExamValidtime(DateUtils.convertDateTime(red.getExamValidtime(), gap));
                        red.setsReexamValidtime(DateUtils.convertDateTime(red.getReexamValidtime(), gap));
                        red.setsLastexamValidtime(DateUtils.convertDateTime(red.getLastexamValidtime(), gap));
                    }
            );
        }
        return list;
    }
}
