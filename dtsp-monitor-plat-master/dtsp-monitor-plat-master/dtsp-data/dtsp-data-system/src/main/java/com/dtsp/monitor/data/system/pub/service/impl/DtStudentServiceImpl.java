package com.dtsp.monitor.data.system.pub.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.Vo.CalStudentVo;
import com.dtsp.monitor.data.system.pub.Vo.StudentDistrictVo;
import com.dtsp.monitor.data.system.pub.Vo.SubjectDistrictVo;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentQuery;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentResponse;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentVo;
import com.dtsp.monitor.data.system.pub.domain.DtFile;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.dtsp.monitor.data.system.pub.domain.DtStudent;
import com.dtsp.monitor.data.system.pub.enums.Chgtypes;
import com.dtsp.monitor.data.system.pub.mapper.*;
import com.dtsp.monitor.data.system.pub.service.IDtCityService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolChgbasedataService;
import com.dtsp.monitor.data.system.pub.service.IDtStudentService;
import com.dtsp.monitor.data.system.pub.utils.ChgData;
import org.apache.commons.collections.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 学员Service业务层处理
 *
 * @author sh
 * @date 2024-06-24
 */
@Service
public class DtStudentServiceImpl extends ServiceImpl<DtStudentMapper, DtStudent> implements IDtStudentService {

    private static final Logger logger = LoggerFactory.getLogger(DtStudentServiceImpl.class);

    @Resource
    private DtStudentMapper dtStudentMapper;
    @Resource
    private DtTeachRecorddtlMapper dteachRecorddtlMapper;
    @Resource
    private IDtCityService cityService;
    @Resource
    private IDtSchoolChgbasedataService chgbasedataService;
    @Autowired
    private DtJurisdictionMapper dtJurisdictionMapper;
    @Autowired
    private DtSchoolMapper dtSchoolMapper;
    @Autowired
    private DtFileMapper dtFileMapper;

    /**
     * 查询学员
     *
     * @param id 学员主键
     * @return 学员
     */
    @Override
    public DtStudent selectDtStudentById(Integer id) {
        return dtStudentMapper.selectDtStudentById(id);
    }

    /**
     * 查询学员列表
     *
     * @param dtStudent 学员
     * @return 学员
     */
    @Override
    public List<DtStudent> selectDtStudentList(DtStudent dtStudent) {
        return dtStudentMapper.selectDtStudentList(dtStudent);
    }

    /**
     * 新增学员
     *
     * @param dtStudent 学员
     * @return 结果
     */
    @Override
    public int insertDtStudent(DtStudent dtStudent) {
        return dtStudentMapper.insertDtStudent(dtStudent);
    }

    /**
     * 修改学员
     *
     * @param dtStudent 学员
     * @return 结果
     */
    @Override
    public int updateDtStudent(DtStudent dtStudent) {
        return dtStudentMapper.updateDtStudent(dtStudent);
    }

    /**
     * 批量删除学员
     *
     * @param ids 需要删除的学员主键
     * @return 结果
     */
    @Override
    public int deleteDtStudentByIds(String ids) {
        return dtStudentMapper.deleteDtStudentByIds(Convert.toStrArray(ids));
    }

    @Override
    public int deleteDtStudentById(Integer id) {
        return dtStudentMapper.deleteDtStudentById(id);
    }

    @Override
    public DtStudent queryByIdcard(String cardtype, String idcard) {
        return dtStudentMapper.queryByIdcard(cardtype, idcard);
    }

    @Override
    public DtStudent queryByStunum(String stunum) {
        return dtStudentMapper.queryByStunum(stunum);
    }

    @Override
    public List<DtStudentResponse> selectStudentList(DtStudentQuery dtStudent) {

        List<DtStudentResponse> list = dtStudentMapper.queryDtStudentList(dtStudent);
        //查询 province, city,district,schoolname,jurname,districtName
        Set<String> inscodes = list.stream()
                .map(DtStudentResponse::getInscode)
                .collect(Collectors.toCollection(HashSet::new));
        List<DtSchool> schools;
        if(!inscodes.isEmpty()){
            schools = dtSchoolMapper.queryByInscodes(inscodes);

        } else {
            schools = new ArrayList<>();
        }

        //System.out.println("........."+schools.size());

        //查询文件路径 url AS avatar
        Set<String> fileids = list.stream()
                .map(DtStudentResponse::getPhoto)
                .collect(Collectors.toCollection(HashSet::new));
        List<DtFile> files;
        if (!fileids.isEmpty()){
            files = dtFileMapper.queryByFileids(fileids);

        } else {
            files = new ArrayList<>();
        }
        Map<String,String> filemap = new HashMap<>();
        if(!files.isEmpty()){
            for (DtFile file : files) {
                filemap.put(String.valueOf(file.getFileId()),file.getUrl());
            }
        }
        if (CollectionUtils.isNotEmpty(list)) {
            //转换时间格式
            list.forEach(st -> {
                if(!schools.isEmpty()){
                    for (DtSchool school : schools) {
                        if(st.getInscode().equals(school.getInscode())){
                            //province, city,district,schoolname,jurname,districtName
                            st.setProvince(school.getProvince());
                            st.setCity(school.getCity());
                            st.setDistrict(school.getDistrict());
                            st.setSchoolname(school.getSchoolname());
                            st.setJurname(school.getJurname());
                            st.setDistrictName(school.getDistrictname());
                        }
                    }
                }
                if(!files.isEmpty()){
                    st.setAvatar(filemap.get(st.getPhoto()));
                }
                        st.setApplydate(this.convert(st.getApplydate()));
                        int length = st.getIdcard().length();
                        String temp1 = st.getIdcard().substring(0, 6);
                        String temp2 = "********";
                        String temp3 = st.getIdcard().substring(length - 3, length);
                        st.setIdcard(temp1 + temp2 + temp3);
                    }
            );
        }
        return list;
    }

    @Override
    public DtStudentVo selectDtStudentVoById(Integer id) {
        DtStudentVo studsentVo = dtStudentMapper.selectStudentVo(id);
        Map<String, String> city = cityService.selectCity(studsentVo.getCity());
        if (Objects.nonNull(city)) {
            studsentVo.setDistrictName(city.get("proName") + city.get("cityName"));
        }
        return studsentVo;
    }

    @Override
    public DtStudentVo selectDtStudentVoByStunum(String stunum) {
        return dtStudentMapper.selectDtStudentVoByStunum(stunum);
    }

    @Override
    public List<DtStudent> querychangeRecord(Integer id) {
        List<DtStudent> list = new ArrayList<>();
        DtStudent student = dtStudentMapper.selectDtStudentById(id);
        if (Objects.nonNull(student)) {
            DtSchoolChgbasedata query = new DtSchoolChgbasedata();
            query.setInscode(student.getInscode());
            query.setChgtype(Chgtypes.STUDENT.getCode());
            query.setBasecode(student.getStunum());
            List<DtSchoolChgbasedata> chgList = chgbasedataService.selectDtSchoolChgbasedataList(query);
            if (CollectionUtils.isNotEmpty(chgList)) {
                chgList.forEach(chg -> {
                    logger.info("查询学员变更记录：{}", JSONObject.toJSONString(chg));
                    String newData = chg.getNewData();
                    if (StringUtils.isNotEmpty(newData)) {
                        List<ChgData> rnumList = JSONObject.parseArray(newData, ChgData.class);
                        if (CollectionUtils.isNotEmpty(rnumList)) {
                            Map<String, String> map = rnumList.stream().collect(Collectors.toMap(ChgData::getField, ChgData::getValue));
                            logger.info("查询学员变更记录：map={}", JSONObject.toJSONString(map));
                            DtStudent stu = this.MapToDtStudent(map);
                            list.add(stu);
                        }
                    }
                });
            }
        }
        return list;
    }

    @Override
    public int calStudentCntBetweenTime(LocalDateTime startTime, LocalDateTime endTime,List<Long> jurids,List<Long> schoolids) {
        return dtStudentMapper.calStudentCntBetweenTime(startTime, endTime,jurids,schoolids);
    }

    @Override
    public List<CalStudentVo> calStudentByDistrict() {
        List<CalStudentVo> list = new ArrayList<>();

        List<Long> jurids = new ArrayList<>();
        List<Long> schoolids = new ArrayList<>();
        if(!ShiroUtils.getSysUser().isAdmin()){
            jurids = dtJurisdictionMapper.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            schoolids = dtSchoolMapper.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
        }

        List<String> districtNameList = this.dtSchoolMapper.queryGroupBySchoolname();
        // 本年
        LocalDate today = LocalDate.now();
        LocalDate firstDayofyear = today.withDayOfYear(1);
        LocalDateTime startofYear = LocalDateTime.of(firstDayofyear, LocalTime.MIN);
        List<StudentDistrictVo> students = dtStudentMapper.queryStudentByDistrict(startofYear,jurids,schoolids);
        List<SubjectDistrictVo> subjectStudents = dteachRecorddtlMapper.querySubjectByDistrict(startofYear,jurids,schoolids);
        Map<String, List<SubjectDistrictVo>> subMap;
        if (CollectionUtils.isNotEmpty(students)) {
            Map<String, List<StudentDistrictVo>> map = students.stream()
                    .filter(s -> StringUtils.isNotEmpty(s.getDistrictName()))
                    .collect(Collectors.groupingBy(StudentDistrictVo::getDistrictName));
            if (CollectionUtils.isNotEmpty(subjectStudents)) {
                subMap = subjectStudents.stream().filter(s -> StringUtils.isNotEmpty(s.getDistrictName())).collect(Collectors.groupingBy(SubjectDistrictVo::getDistrictName));
            } else {
                subMap = null;
            }
            //CalStudentVo calStudentVo = null;
            //for (Map.Entry<String, List<StudentDistrictVo>> entry : map.entrySet()) {
            districtNameList.stream().forEach(distName -> {
                CalStudentVo calStudentVo = new CalStudentVo();
                calStudentVo.setDistrictName(distName);
                List<StudentDistrictVo> vos = map.get(distName);
                if(ObjectUtil.isNotEmpty(vos)){
                    if (CollectionUtils.isNotEmpty(vos)) {
                        calStudentVo.setCnt(vos.size());
                        List<StudentDistrictVo> graVos = vos.stream().filter(v -> "5".equals(v.getStatus())).collect(Collectors.toList());
                        if (CollectionUtils.isNotEmpty(graVos)) {
                            calStudentVo.setGraCnt(graVos.size());
                        }
                    }
                    if (Objects.nonNull(subMap)) {
                        List<SubjectDistrictVo> subjectVos = subMap.get(distName);
                        if(ObjectUtil.isNotEmpty(subjectVos)) {
                            List<SubjectDistrictVo> subject1Vos = subjectVos.stream().filter(v -> "1".equals(v.getSubjectid())).collect(Collectors.toList());
                            List<SubjectDistrictVo> subject23Vos = subjectVos.stream().filter(v -> ("2".equals(v.getSubjectid()) || "3".equals(v.getSubjectid()))).collect(Collectors.toList());
                            List<SubjectDistrictVo> subject4Vos = subjectVos.stream().filter(v -> "4".equals(v.getSubjectid())).collect(Collectors.toList());
                            if (CollectionUtils.isNotEmpty(subject1Vos)) {
                                calStudentVo.setSub1Cnt(subject1Vos.size());
                            }
                            if (CollectionUtils.isNotEmpty(subject23Vos)) {
                                calStudentVo.setSub23Cnt(subject23Vos.size());
                            }
                            if (CollectionUtils.isNotEmpty(subject4Vos)) {
                                calStudentVo.setSub4Cnt(subject4Vos.size());
                            }
                        }
                    }
                }

                list.add(calStudentVo);
            });
        }
        return list;
    }

    private DtStudent MapToDtStudent(Map<String, String> map) {
        DtStudent student = new DtStudent();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            try {
                Field field = student.getClass().getDeclaredField(key);// 获取实field.setAccessible(true);// 设置属性可访问
                field.setAccessible(true);
                field.set(student, value);// 设置属性值}catch(NosuchFieldExceptionIllegalAccessException e){e.printstackTrace();
            } catch (Exception e) {

            }
        }
        return student;

    }

    public String convert(String input) {
        String pattern = "(\\d{4})(\\d{2})(\\d{2})";
        String replacement = "$1-$2-$3";
        Pattern p = Pattern.compile(pattern);
        Matcher m = p.matcher(input);
        return m.replaceAll(replacement);
    }
}
