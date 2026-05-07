package top.rangming.gs.dt169.service.record;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import top.rangming.gs.dt169.dal.dataobject.record.TeachRecordDO;
import top.rangming.gs.dt169.dal.mysql.record.TeachRecordMapper;
import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.common.util.object.BeanUtils;
import top.rangming.gs.dt169.controller.admin.record.vo.RecordPagSelectVO;
import top.rangming.gs.dt169.controller.admin.record.vo.RecordPageReqVO;
import top.rangming.gs.dt169.controller.admin.record.vo.RecordPageResVO;
import top.rangming.gs.dt169.dal.dataobject.record.TeachRecorddtlDO;
import top.rangming.gs.dt169.dal.dataobject.school.SchoolDO;
import top.rangming.gs.dt169.dal.dataobject.student.StudentDO;
import top.rangming.gs.dt169.dal.mysql.record.TeachRecorddtlMapper;
import top.rangming.gs.dt169.dal.mysql.school.SchoolMapper;
import top.rangming.gs.dt169.dal.mysql.student.StudentMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import top.rangming.gs.framework.ip.core.enums.AreaTypeEnum;
import top.rangming.gs.framework.ip.core.utils.AreaUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Validated
public class RecordServiceImpl implements RecordService {


    @Resource
    private StudentMapper studentMapper;
    @Resource
    private TeachRecordMapper teachRecordMapper;
    @Autowired
    private SchoolMapper schoolMapper;

    @Override
    public TeachRecordDO getBaseInfo(String recnum) {
        return null;
    }

    @Override
    public PageResult<RecordPageResVO> getPage(RecordPageReqVO reqVO) {
        // 处理分页参数默认值
        if (reqVO.getPageNo() == null || reqVO.getPageNo() < 1) {
            reqVO.setPageNo(1);
        }
        if (reqVO.getPageSize() == null || reqVO.getPageSize() < 1) {
            reqVO.setPageSize(10);
        }

        // 使用 MyBatis Plus 的分页对象
        IPage<RecordPageResVO> page = new Page<>(reqVO.getPageNo(), reqVO.getPageSize());
        teachRecordMapper.getPage(page, reqVO);
        return new PageResult<>(page.getRecords(), page.getTotal());
    }

    /*@Override
    public PageResult<RecordPageResVO> getRecPage(RecordPageReqVO pageReqVO) {

        SchoolDO schoolDO = schoolMapper.selectOne(
                new LambdaQueryWrapper<SchoolDO>()
                        .select(SchoolDO::getInscode)
                        .eq(SchoolDO::getSchoolname, pageReqVO.getSchoolname())
        );

        String inscode = schoolDO != null ? schoolDO.getInscode() : null;
        if(pageReqVO.getSchoolname()!=null&&!pageReqVO.getSchoolname().isEmpty()&&inscode==null){
            //查询不存在驾校
            return new PageResult<>(Collections.emptyList(), 0L);
        }


        RecordPagSelectVO teachRecorddtlDOReq = RecordPagSelectVO.builder()
                .subjectid(pageReqVO.getSubjectid())
//                .coachName(pageReqVO.getCoachName())
//                .licnum(pageReqVO.getLicnum())
                .inscode(inscode)
                .studentName(pageReqVO.getStudentName())
                .traintype(pageReqVO.getTraintype())
                .reqstarttime(pageReqVO.getStarttime())
                .reqendtime(pageReqVO.getEndtime())
//                .busiType(pageReqVO.getBusiType())
                .checkState(pageReqVO.getCheckState())
                .build();
        teachRecorddtlDOReq.setUpdateTime(pageReqVO.getUpdateTime());

        teachRecorddtlDOReq.setPageNo(pageReqVO.getPageNo());
        teachRecorddtlDOReq.setPageSize(pageReqVO.getPageSize());
        System.out.println("teachRecorddtlDOReq"+teachRecorddtlDOReq);
        PageResult<TeachRecorddtlDO> teachRecorddtlDOPageResult = teachRecorddtlMapper.selectPage(teachRecorddtlDOReq);

// 收集所有的 stunum，去 student 表查出对应信息（避免每条记录去查）
        Set<String> stunumSet = teachRecorddtlDOPageResult.getList().stream()
                .map(TeachRecorddtlDO::getStunum)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        System.out.println("stunumSet"+stunumSet);
// 查询 student 表（使用 Mapper、Service 等）
        if(stunumSet.isEmpty()){
            //没有对应匹配的学生，直接返回空
            return new PageResult<>(Collections.emptyList(), 0L);
        }
        List<StudentDO> studentList = studentMapper.selectList(
                new LambdaQueryWrapper<StudentDO>()
                        .in(StudentDO::getStunum, stunumSet)
        );

// 转换成 Map 便于快速查找

        Map<String, StudentDO> studentMap = studentList.stream()
                .collect(Collectors.toMap(StudentDO::getStunum, Function.identity()));
// 1. 从所有记录中提取出 schoolId 集合
        Set<String> schoolIdSet = teachRecorddtlDOPageResult.getList().stream()
                .map(TeachRecorddtlDO::getInscode)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

// 2. 一次性查询学校信息
        List<SchoolDO> schoolList = schoolMapper.selectList(
                new LambdaQueryWrapper<SchoolDO>()
                        .in(SchoolDO::getInscode, schoolIdSet)
        );

// 3. 转成 Map 方便后续查找
        Map<String, SchoolDO> schoolMap = schoolList.stream()
                .collect(Collectors.toMap(SchoolDO::getInscode, Function.identity()));

// 转换 VO
        List<RecordPageResVO> resList = teachRecorddtlDOPageResult.getList().stream().map(record -> {
            RecordPageResVO vo = new RecordPageResVO();
            // 复制字段
            BeanUtils.copyProperties(record, vo);
            // 设置 studentName 和 cardNumber
            StudentDO student = studentMap.get(record.getStunum());
            if (student != null) {
                vo.setStudentName(student.getStudentName());
                vo.setCardNumber(student.getIdcard());
            }
            // 设置学校名称
            SchoolDO school = schoolMap.get(record.getInscode());
            if (school != null) {
                vo.setSchoolname(school.getSchoolname()); // 确保 VO 有这个字段
            }
            return vo;
        }).collect(Collectors.toList());

// 构建新的 PageResult
        PageResult<RecordPageResVO> result = new PageResult<>();
        result.setList(resList);
        result.setTotal(teachRecorddtlDOPageResult.getTotal());
        return result;
    }*/



}
