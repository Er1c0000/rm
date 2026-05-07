package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.domain.Ztree;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.Vo.CheckTotalVo;
import com.dtsp.monitor.data.system.pub.Vo.RealCntVo;
import com.dtsp.monitor.data.system.pub.Vo.RealDataVo;
import com.dtsp.monitor.data.system.pub.Vo.SchoolDistrictVo;
import com.dtsp.monitor.data.system.pub.Vo.student.DtSchoolStatusTotalVo;
import com.dtsp.monitor.data.system.pub.Vo.student.DtSchoolStuTotalVo;
import com.dtsp.monitor.data.system.pub.domain.DtCity;
import com.dtsp.monitor.data.system.pub.domain.DtJurisdiction;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.mapper.DtCityMapper;
import com.dtsp.monitor.data.system.pub.mapper.DtJurisdictionMapper;
import com.dtsp.monitor.data.system.pub.mapper.DtSchoolMapper;
import com.dtsp.monitor.data.system.pub.service.*;
import org.apache.commons.collections.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class SchoolServiceImpl extends ServiceImpl<DtSchoolMapper, DtSchool> implements IDtSchoolService {
    private static final Logger logger = LoggerFactory.getLogger(SchoolServiceImpl.class);
    @Autowired
    private DtSchoolMapper dtSchoolMapper;
    @Autowired
    private IDtCarService carService;
    @Autowired
    private IDtCoachService coachService;
    @Autowired
    private IDtStudentService studentService;

    @Autowired
    private IDtRegionsService dtRegionsService;

    @Autowired
    private IDtStudentGraduateService graduateService;
    @Autowired
    private DtJurisdictionMapper dtJurisdictionMapper;

    @Autowired
    private DtCityMapper dtCityMapper;

    @Override
    public DtSchool queryBySchoolName(String schoolname) {
        return dtSchoolMapper.queryBySchoolName(schoolname);
    }

    @Override
    public DtSchool queryByInscode(String inscode) {
        return dtSchoolMapper.queryByInscode(inscode);
    }

    /**
     * 查询培训机构，即驾校
     *
     * @param id 培训机构，即驾校主键
     * @return 培训机构，即驾校
     */
    @Override
    public DtSchool selectDtSchoolById(Long id) {
        return dtSchoolMapper.selectDtSchoolById(id);
    }

    /**
     * 查询培训机构，即驾校列表
     *
     * @param dtSchool 培训机构，即驾校
     * @return 培训机构，即驾校
     */
    @Override
    public List<DtSchool> selectDtSchoolList(DtSchool dtSchool) {
        return dtSchoolMapper.selectDtSchoolList(dtSchool);
    }

    @Override
    public List<DtSchoolStuTotalVo> selectDtSchoolStuList(DtSchool dtSchool) {
        return dtSchoolMapper.selectDtSchoolStuList(dtSchool);
    }

    @Override
    public List<DtSchoolStatusTotalVo> selectDtSchoolStatusList(DtSchool dtSchool) {
        return dtSchoolMapper.selectDtSchoolStatusList(dtSchool);
    }

    /**
     * 新增培训机构，即驾校
     *
     * @param dtSchool 培训机构，即驾校
     * @return 结果
     */
    @Override
    public int insertDtSchool(DtSchool dtSchool) {
        //dtSchool.setCreateTime(DateUtils.getNowDate());
        return dtSchoolMapper.insertDtSchool(dtSchool);
    }

    /**
     * 修改培训机构，即驾校
     *
     * @param dtSchool 培训机构，即驾校
     * @return 结果
     */
    @Override
    public int updateDtSchool(DtSchool dtSchool) {
        //dtSchool.setUpdateTime(DateUtils.getNowDate());
        return dtSchoolMapper.updateDtSchool(dtSchool);
    }

    /**
     * 批量删除培训机构，即驾校
     *
     * @param ids 需要删除的培训机构，即驾校主键
     * @return 结果
     */
    @Override
    public int deleteDtSchoolByIds(String ids) {
        return dtSchoolMapper.deleteDtSchoolByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除培训机构，即驾校信息
     *
     * @param id 培训机构，即驾校主键
     * @return 结果
     */
    @Override
    public int deleteDtSchoolById(Long id) {
        return dtSchoolMapper.deleteDtSchoolById(id);
    }

    @Override
    public int changeStatus(String ids, Integer status) {
        return dtSchoolMapper.changeStatus(Convert.toStrArray(ids), status);
    }

    @Override
    public RealDataVo countRealData() {
        RealDataVo realDataVo = new RealDataVo();
        List<Long> jurids = new ArrayList<>();
        List<Long> schoolids = new ArrayList<>();
        if(!ShiroUtils.getSysUser().isAdmin()){
            jurids = dtJurisdictionMapper.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            schoolids = dtSchoolMapper.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
        }

        int schoolCnt = dtSchoolMapper.calSchoolCnt(jurids,schoolids);
        int carCnt = carService.calCarCnt(jurids,schoolids);
        int coachCnt = coachService.calCoachCnt(jurids,schoolids);
        int regionCnt = dtRegionsService.calRegionCnt(jurids,schoolids);
        realDataVo.setSchoolCnt(schoolCnt);
        realDataVo.setCarCnt(carCnt);
        realDataVo.setCoachCnt(coachCnt);
        realDataVo.setRegionCnt(regionCnt);
        LocalDate today = LocalDate.now();
        LocalDate firstDayOfMonth = today.with(TemporalAdjusters.firstDayOfMonth());
        LocalDate lastDayofMonth = today.with(TemporalAdjusters.lastDayOfMonth());
        LocalDate firstDayofyear = today.withDayOfYear(1);
        LocalDate lastDayofyear = today.withDayOfYear(today.lengthOfYear());
        // 当日
        LocalDateTime startofDay = LocalDateTime.of(today, LocalTime.MIN);
        LocalDateTime endofDay = LocalDateTime.of(today, LocalTime.MAX);
        // 本月
        LocalDateTime startofMonth = LocalDateTime.of(firstDayOfMonth, LocalTime.MIN);
        LocalDateTime endofMonth = LocalDateTime.of(lastDayofMonth, LocalTime.MAX);
        // 本年
        LocalDateTime startofYear = LocalDateTime.of(firstDayofyear, LocalTime.MIN);
        LocalDateTime endofyear = LocalDateTime.of(lastDayofyear, LocalTime.MAX);
        logger.info("时间段：startofDay={},endofDay={}", startofDay, endofDay);
        logger.info("时间段：startofMonth={},endofMonth={}", startofMonth, endofMonth);
        logger.info("时间段：startofYear={},endofyear={}", startofYear, endofyear);
        //计算今日新增
        int stuDayInc = studentService.calStudentCntBetweenTime(startofDay, endofDay,jurids,schoolids);
        //计算本月新增
        int stuMonthInc = studentService.calStudentCntBetweenTime(startofMonth, endofMonth,jurids,schoolids);
        //计算本年新增
        int stuYearInc = studentService.calStudentCntBetweenTime(startofYear, endofyear,jurids,schoolids);
        logger.info("时间段查询结果：stuDayInc={},stuMonthInc={},stuYearInc={}", stuDayInc, stuMonthInc, stuYearInc);
        //今日结业学员数
        int stuDayGra = graduateService.calGraduatetCntBetweenTime(startofDay, endofDay,jurids,schoolids);
        //计算本月新增
        int stuMonthGra = graduateService.calGraduatetCntBetweenTime(startofMonth, endofMonth,jurids,schoolids);
        //计算本年新增
        int stuYearGra = graduateService.calGraduatetCntBetweenTime(startofYear, endofyear,jurids,schoolids);
        realDataVo.setStuDayInc(stuDayInc);
        realDataVo.setStuMonthInc(stuMonthInc);
        realDataVo.setStuYearInc(stuYearInc);
        realDataVo.setStuDayGra(stuDayGra);
        realDataVo.setStuMonthGra(stuMonthGra);
        realDataVo.setStuYearGra(stuYearGra);
        return realDataVo;
    }

    @Override
    public List<Long> selectSchoolidsByUserid(Long userId) {
        return dtSchoolMapper.selectSchoolidsByUserid(userId);
    }

    @Override
    public List<Ztree> userSchoolTreeData(DtSchool school) {
        List<Ztree> ztrees = new ArrayList<Ztree>();
        DtJurisdiction jurisdiction = new DtJurisdiction();
        jurisdiction.setFjurid(1L);
        if (!ShiroUtils.getSysUser().isAdmin()) {
            List<Long> jurids = dtJurisdictionMapper.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
            jurisdiction.setJurids(jurids);
        }
        List<DtJurisdiction> jurisdictions = dtJurisdictionMapper.selectDtJurisdictionList(jurisdiction);
        List<Long> exsitjurids = new ArrayList<>();
        List<Long> exsitschoolids = new ArrayList<>();
        if (StringUtils.isNotNull(school.getUserId())) {
            exsitjurids = dtJurisdictionMapper.selectJuridsByUserid(school.getUserId());
            exsitschoolids = dtSchoolMapper.selectSchoolidsByUserid(school.getUserId());
        }
        for (int i = 0; i < jurisdictions.size(); i++) {
            Ztree ztree = new Ztree();
            ztree.setId(jurisdictions.get(i).getJurid());
            ztree.setName(jurisdictions.get(i).getJurname());
            ztree.setTitle(jurisdictions.get(i).getJurname());
            ztree.setpId(0L);
            ztree.setType("JUR");
            if (!exsitjurids.isEmpty()) {
                for (Long exsitjurid : exsitjurids) {
                    if (jurisdictions.get(i).getJurid() == exsitjurid) {
                        ztree.setChecked(true);
                        break;
                    }

                }
            }
            DtSchool queryschool = new DtSchool();
            queryschool.setJurid(jurisdictions.get(i).getJurid());
            List<DtSchool> schools = dtSchoolMapper.selectDtSchoolList(queryschool);
            for (int j = 0; j < schools.size(); j++) {
                Ztree cztree = new Ztree();
                cztree.setId(schools.get(j).getId());
                cztree.setName(schools.get(j).getSchoolname());
                cztree.setTitle(schools.get(j).getSchoolname());
                cztree.setpId(schools.get(j).getJurid());
                cztree.setType("SCH");
                if (!exsitschoolids.isEmpty()) {
                    for (Long exsitschoolid : exsitschoolids) {
                        if (schools.get(j).getId() == exsitschoolid) {
                            cztree.setChecked(true);
                            break;
                        }
                    }
                }
                ztrees.add(cztree);
            }
            ztrees.add(ztree);
        }
        return ztrees;
    }


    @Override
    public List<RealCntVo> calSchoolCntByDistrict() {
        List<RealCntVo> realCntList = new ArrayList<>();
        List<Long> jurids = new ArrayList<>();
        List<Long> schoolids = new ArrayList<>();
        if(!ShiroUtils.getSysUser().isAdmin()){
            jurids = dtJurisdictionMapper.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            schoolids = dtSchoolMapper.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
        }

        List<SchoolDistrictVo> list = dtSchoolMapper.querySchoolByDistrict(jurids,schoolids);
        if (CollectionUtils.isNotEmpty(list)) {
            Map<String, List<SchoolDistrictVo>> map = list.stream().filter(s -> StringUtils.isNotEmpty(s.getDistrictName())).collect(Collectors.groupingBy(SchoolDistrictVo::getDistrictName));
            RealCntVo realCntVo = null;
            for (Map.Entry<String, List<SchoolDistrictVo>> entry : map.entrySet()) {
                realCntVo = new RealCntVo();
                List<SchoolDistrictVo> vos = map.get(entry.getKey());
                realCntVo.setDistrictName(entry.getKey());
                if (CollectionUtils.isNotEmpty(vos)) {
                    realCntVo.setCnt(vos.size());
                } else {
                    realCntVo.setCnt(0);
                }
                realCntList.add(realCntVo);
            }
        }
        return realCntList;
    }

    @Override
    public List<DtSchool> queryBySchoolname(String schoolname) {
        return dtSchoolMapper.queryBySchoolname(schoolname);
    }

    @Override
    public List<Ztree> selectDistrictTree() {
        List<DtSchool> schools = dtSchoolMapper.selectDtSchoolList(null);
        Set<String> provinces = new HashSet<>();
        Set<String> citys = new HashSet<>();
        Set<String> districts = new HashSet<>();
        for (DtSchool school : schools) {
            provinces.add(school.getProvince());
            citys.add(school.getCity());
            districts.add(school.getDistrict());
        }
        List<DtCity> provinceList = dtCityMapper.selectCityByCodes(provinces);
        List<DtCity> cityList = dtCityMapper.selectCityByCodes(citys);
        List<DtCity> districtList = dtCityMapper.selectCityByCodes(districts);
        List<Ztree> ztrees = new ArrayList<>();
        for (DtCity city : provinceList) {
            Ztree ztree = new Ztree();
            ztree.setId(Long.valueOf(city.getCode()));
            ztree.setpId(Long.valueOf(city.getParentCode()));
            ztree.setName(city.getName());
            ztree.setTitle(city.getName());
            ztree.setType(String.valueOf(city.getCitylevel()));
            ztrees.add(ztree);
        }
        for (DtCity city : cityList) {
            Ztree ztree = new Ztree();
            ztree.setId(Long.valueOf(city.getCode()));
            ztree.setpId(Long.valueOf(city.getParentCode()));
            ztree.setName(city.getName());
            ztree.setTitle(city.getName());
            ztree.setType(String.valueOf(city.getCitylevel()));
            ztrees.add(ztree);
        }
        for (DtCity city : districtList) {
            Ztree ztree = new Ztree();
            ztree.setId(Long.valueOf(city.getCode()));
            ztree.setpId(Long.valueOf(city.getParentCode()));
            ztree.setName(city.getName());
            ztree.setTitle(city.getName());
            ztree.setType(String.valueOf(city.getCitylevel()));
            ztrees.add(ztree);
        }
        return ztrees;
    }

    @Override
    public CheckTotalVo checkTotalByDistrict() {
        List<Long> jurids = new ArrayList<>();
        List<Long> schoolids = new ArrayList<>();
        if(!ShiroUtils.getSysUser().isAdmin()){
            jurids = dtJurisdictionMapper.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            schoolids = dtSchoolMapper.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
        }

        Long schoolCheck = dtSchoolMapper.querySchoolCheckByDistrict(jurids,schoolids);
        Long schoolUnCheck = dtSchoolMapper.querySchoolUnCheckByDistrict(jurids,schoolids);
        CheckTotalVo vo = new CheckTotalVo();
        vo.setSchoolCheck(schoolCheck);
        vo.setSchoolUnCheck(schoolUnCheck);
        return vo;
    }
}
