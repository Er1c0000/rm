package com.dtsp.monitor.data.system.pub.service.impl;

import java.time.LocalDateTime;
import java.util.*;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.base.common.utils.DateUtils;
import com.dtsp.monitor.data.system.pub.Vo.StudentGraduateVo;
import com.dtsp.monitor.data.system.pub.domain.DtStudentGraduate;
import com.dtsp.monitor.data.system.pub.mapper.DtStudentGraduateMapper;
import com.dtsp.monitor.data.system.pub.service.IDtCityService;
import com.dtsp.monitor.data.system.pub.service.IDtStudentGraduateService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;


/**
 * 学员结业Service业务层处理
 *
 * @author sh
 * @date 2024-07-19
 */
@Service
public class DtStudentGraduateServiceImpl extends ServiceImpl<DtStudentGraduateMapper, DtStudentGraduate> implements IDtStudentGraduateService {
    @Autowired
    private DtStudentGraduateMapper dtStudentGraduateMapper;
    @Resource
    private IDtCityService cityService;
    /**
     * 查询学员结业
     *
     * @param id 学员结业主键
     * @return 学员结业
     */
    @Override
    public DtStudentGraduate selectDtStudentGraduateById(Long id) {
        return dtStudentGraduateMapper.selectDtStudentGraduateById(id);
    }

    /**
     * 查询学员结业列表
     *
     * @param dtStudentGraduate 学员结业
     * @return 学员结业
     */
    @Override
    public List<DtStudentGraduate> selectDtStudentGraduateList(DtStudentGraduate dtStudentGraduate) {
        return dtStudentGraduateMapper.selectDtStudentGraduateList(dtStudentGraduate);
    }

    /**
     * 新增学员结业
     *
     * @param dtStudentGraduate 学员结业
     * @return 结果
     */
    @Override
    public int insertDtStudentGraduate(DtStudentGraduate dtStudentGraduate) {
//        dtStudentGraduate.setCreateTime(DateUtils.getNowDate());
        return dtStudentGraduateMapper.insertDtStudentGraduate(dtStudentGraduate);
    }

    /**
     * 修改学员结业
     *
     * @param dtStudentGraduate 学员结业
     * @return 结果
     */
    @Override
    public int updateDtStudentGraduate(DtStudentGraduate dtStudentGraduate) {
//        dtStudentGraduate.setUpdateTime(DateUtils.getNowDate());
        return dtStudentGraduateMapper.updateDtStudentGraduate(dtStudentGraduate);
    }

    /**
     * 批量删除学员结业
     *
     * @param ids 需要删除的学员结业主键
     * @return 结果
     */
    @Override
    public int deleteDtStudentGraduateByIds(String ids) {
        return dtStudentGraduateMapper.deleteDtStudentGraduateByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除学员结业信息
     *
     * @param id 学员结业主键
     * @return 结果
     */
    @Override
    public int deleteDtStudentGraduateById(Long id) {
        return dtStudentGraduateMapper.deleteDtStudentGraduateById(id);
    }

    @Override
    public List<DtStudentGraduate> selectDtStudentGraduateDtlById(Long id) {
        return dtStudentGraduateMapper.selectDtStudentGraduateDtlById(id);
    }


    /**
     * @Author liuchuanping
     * @Description 去除重复姓名，返回姓名
     * @Date 2024/07/25 11:49
     **/

    @Override
    public List<DtStudentGraduate> selectDtUniqueName(DtStudentGraduate dtStudentGraduate) {
        List<DtStudentGraduate> list = dtStudentGraduateMapper.selectDtStudentGraduateList(dtStudentGraduate);

        // 使用Set进行去重
        Set<String> uniqueSchoolNames = new HashSet<>();
        for (DtStudentGraduate student : list) {
            uniqueSchoolNames.add(student.getSchoolName());
        }

        // 重新构造一个包含去重后学校名称的DtStudentGraduate列表
        // 这一步是可选的，视需求而定
        List<DtStudentGraduate> uniqueList = new ArrayList<>();
        for (String schoolName : uniqueSchoolNames) {
            DtStudentGraduate uniqueStudent = new DtStudentGraduate();
            uniqueStudent.setSchoolName(schoolName);
            uniqueList.add(uniqueStudent);
        }
        return uniqueList;
    }

    @Override
    public int calGraduatetCntBetweenTime(LocalDateTime startTime, LocalDateTime endTime,List<Long> jurids,List<Long> schoolids) {
        return dtStudentGraduateMapper.calGraduatetCntBetweenTime(startTime, endTime,jurids,schoolids);
    }

    @Override
    public StudentGraduateVo selectStudentGraduateById(Long id) {
        StudentGraduateVo vo = dtStudentGraduateMapper.selectStudentGraduateById(id);
        Map<String, String> city = cityService.selectCity(vo.getCity());
        if (Objects.nonNull(city)) {
            vo.setDistrictName(city.get("proName") + city.get("cityName") + vo.getDistrictName());
        }
        return vo;
    }
}
