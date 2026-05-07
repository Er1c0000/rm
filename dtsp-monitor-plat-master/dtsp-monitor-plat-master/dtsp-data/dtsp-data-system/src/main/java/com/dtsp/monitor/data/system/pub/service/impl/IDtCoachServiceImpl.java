package com.dtsp.monitor.data.system.pub.service.impl;

import cn.hutool.extra.pinyin.PinyinUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.Vo.CheckTotalVo;
import com.dtsp.monitor.data.system.pub.Vo.CoachDistrictVo;
import com.dtsp.monitor.data.system.pub.Vo.RealCntVo;
import com.dtsp.monitor.data.system.pub.domain.DtCoach;
import com.dtsp.monitor.data.system.pub.domain.DtFile;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.mapper.DtCoachMapper;
import com.dtsp.monitor.data.system.pub.mapper.DtFileMapper;
import com.dtsp.monitor.data.system.pub.mapper.DtJurisdictionMapper;
import com.dtsp.monitor.data.system.pub.mapper.DtSchoolMapper;
import com.dtsp.monitor.data.system.pub.service.IDtCoachService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
public class IDtCoachServiceImpl extends ServiceImpl<DtCoachMapper, DtCoach> implements IDtCoachService {

    @Autowired
    private DtCoachMapper dtCoachMapper;
    @Autowired
    private DtJurisdictionMapper dtJurisdictionMapper;
    @Autowired
    private DtSchoolMapper dtSchoolMapper;

    @Autowired
    private DtFileMapper dtFileMapper;


    @Override
    public DtCoach queryByCoachnum(String coachnum) {
        return dtCoachMapper.queryByCoachnum(coachnum);
    }

    @Override
    public DtCoach queryByIdcard(String idcard) {
        return dtCoachMapper.queryByIdcard(idcard);
    }

    /**
     * 查询教练信息
     *
     * @param id 教练信息主键
     * @return 教练信息
     */
    @Override
    public DtCoach selectDtCoachById(Long id) {
        DtCoach coach = dtCoachMapper.selectDtCoachById(id);
        Set<String> fileids = new HashSet<>();
        fileids.add(coach.getPhoto());
        List<DtFile> files = dtFileMapper.queryByFileids(fileids);
        Map<String,String> filemap = new HashMap<>();
        if(!files.isEmpty()){
            for (DtFile file : files) {
                filemap.put(String.valueOf(file.getFileId()),file.getUrl());
            }
        }
        if(!files.isEmpty()){
            if(filemap.get(coach.getPhoto()) != null){
                coach.setPhotourl(filemap.get(coach.getPhoto()));
            }else{
                coach.setPhotourl(coach.getPhoto());
            }
        }else{
            coach.setPhotourl(coach.getPhoto());
        }

        return coach;
    }

    /**
     * 查询教练信息列表
     *
     * @param dtCoach 教练信息
     * @return 教练信息
     */
    @Override
    public List<DtCoach> selectDtCoachList(DtCoach dtCoach) {
        return dtCoachMapper.selectDtCoachList(dtCoach);
    }

    /**
     * 新增教练信息
     *
     * @param dtCoach 教练信息
     * @return 结果
     */
    @Override
    public int insertDtCoach(DtCoach dtCoach) {
        //dtCoach.setCreateTime(DateUtils.getNowDate());
        return dtCoachMapper.insertDtCoach(dtCoach);
    }

    /**
     * 修改教练信息
     *
     * @param dtCoach 教练信息
     * @return 结果
     */
    @Override
    public int updateDtCoach(DtCoach dtCoach) {
        //dtCoach.setUpdateTime(DateUtils.getNowDate());
        return dtCoachMapper.updateDtCoach(dtCoach);
    }

    /**
     * 批量删除教练信息
     *
     * @param ids 需要删除的教练信息主键
     * @return 结果
     */
    @Override
    public int deleteDtCoachByIds(String ids) {
        return dtCoachMapper.deleteDtCoachByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除教练信息信息
     *
     * @param id 教练信息主键
     * @return 结果
     */
    @Override
    public int deleteDtCoachById(Integer id) {
        return dtCoachMapper.deleteDtCoachById(id);
    }

    @Override
    public int changeBusistatus(DtCoach dtCoach) {
        return dtCoachMapper.changeBusistatus(dtCoach);
    }

    @Override
    public int calCoachCnt(List<Long> jurids,List<Long> schoolids) {
        return dtCoachMapper.calCoachCnt(jurids,schoolids);
    }

    @Override
    public List<RealCntVo> calCoachCntByDistrict() {
        List<RealCntVo> realCntList = new ArrayList<>();
        List<Long> jurids = new ArrayList<>();
        List<Long> schoolids = new ArrayList<>();
        if(!ShiroUtils.getSysUser().isAdmin()){
            jurids = dtJurisdictionMapper.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            schoolids = dtSchoolMapper.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
        }

        List<CoachDistrictVo> list = dtCoachMapper.queryCoachByDistrict(jurids,schoolids);
        if (CollectionUtils.isNotEmpty(list)) {
            Map<String, List<CoachDistrictVo>> map = list.stream().filter(s -> StringUtils.isNotEmpty(s.getDistrictName())).collect(Collectors.groupingBy(CoachDistrictVo::getDistrictName));
            RealCntVo realCntVo = null;
            for (Map.Entry<String, List<CoachDistrictVo>> entry : map.entrySet()) {
                realCntVo = new RealCntVo();
                List<CoachDistrictVo> vos = map.get(entry.getKey());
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
    public List<DtCoach> queryDtCoachList(DtCoach dtCoach) {
        List<DtCoach> coachList = dtCoachMapper.queryDtCoachList(dtCoach);
        if (CollectionUtils.isNotEmpty(coachList)) {
            Set<String> inscodes = coachList.stream()
                    .map(DtCoach::getInscode)
                    .collect(Collectors.toCollection(HashSet::new));

            List<DtSchool> schools = dtSchoolMapper.queryByInscodes(inscodes);

            Set<String> fileids = coachList.stream()
                    .map(DtCoach::getPhoto)
                    .collect(Collectors.toCollection(HashSet::new));


            List<DtFile> files = dtFileMapper.queryByFileids(fileids);
            Map<String,String> filemap = new HashMap<>();
            if(!files.isEmpty()){
                for (DtFile file : files) {
                    filemap.put(String.valueOf(file.getFileId()),file.getUrl());
                }
            }

            coachList.forEach(coach -> {
                if(!schools.isEmpty()){
                    for (DtSchool school : schools) {
                        if(coach.getInscode().equals(school.getInscode())){
                            coach.setSchoolName(school.getSchoolname());
                            coach.setJurname(school.getJurname());
                        }
                    }
                }

                if(!files.isEmpty()){
                    if(filemap.get(coach.getPhoto()) != null){
                        coach.setPhotourl(filemap.get(coach.getPhoto()));
                    }else{
                        coach.setPhotourl(coach.getPhoto());
                    }
                }else{
                    coach.setPhotourl(coach.getPhoto());
                }
            });
        }


        return coachList;

    }


    @Async
    @Override
    public void createNamePy(List<DtCoach> dtCoachList) {
        dtCoachList.parallelStream().forEach(d->{
            DtCoach upd = new DtCoach();
            upd.setId(d.getId());
            String namePy = PinyinUtil.getFirstLetter(d.getCoachName(), "");
            upd.setNamePy(namePy);
            this.updateById(upd);
        });
        log.info("处理完毕：{} 条", dtCoachList.size());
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

        Long coachCheck = dtCoachMapper.queryCoachCheckByDistrict(jurids,schoolids);
        Long coachUnCheck = dtCoachMapper.queryCoachUnCheckByDistrict(jurids,schoolids);
        CheckTotalVo vo = new CheckTotalVo();
        vo.setCoachCheck(coachCheck);
        vo.setCoachUnCheck(coachUnCheck);
        return vo;
    }
}
