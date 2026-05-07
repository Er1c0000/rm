package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.domain.DtCoach;
import com.dtsp.monitor.data.system.pub.domain.DtFile;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtTransferCoach;
import com.dtsp.monitor.data.system.pub.mapper.DtFileMapper;
import com.dtsp.monitor.data.system.pub.mapper.DtSchoolMapper;
import com.dtsp.monitor.data.system.pub.mapper.DtTransferCoachMapper;
import com.dtsp.monitor.data.system.pub.service.IDtTransferCoachService;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class DtTransferCoachServiceImpl extends ServiceImpl<DtTransferCoachMapper, DtTransferCoach> implements IDtTransferCoachService {
    @Autowired
    private DtTransferCoachMapper dtTransferCoachMapper;
    @Autowired
    private DtSchoolMapper dtSchoolMapper;

    @Autowired
    private DtFileMapper dtFileMapper;
    /**
     * 查询教练员转入信息
     *
     * @param id 教练员转入信息主键
     * @return 教练员转入信息
     */
    @Override
    public DtTransferCoach selectDtTransferCoachById(Long id) {
        return dtTransferCoachMapper.selectDtTransferCoachById(id);
    }

    /**
     * 查询教练员转入信息列表
     *
     * @param dtTransferCoach 教练员转入信息
     * @return 教练员转入信息
     */
    @Override
    public List<DtTransferCoach> selectDtTransferCoachList(DtTransferCoach dtTransferCoach) {
        List<DtTransferCoach> list = dtTransferCoachMapper.selectDtTransferCoachList(dtTransferCoach);
        if (CollectionUtils.isNotEmpty(list)) {
            Set<String> inscodes = list.stream()
                    .map(DtTransferCoach::getInscode)
                    .collect(Collectors.toCollection(HashSet::new));

            List<DtSchool> schools = dtSchoolMapper.queryByInscodes(inscodes);

            Set<String> fileids = list.stream()
                    .map(DtTransferCoach::getPhoto)
                    .collect(Collectors.toCollection(HashSet::new));


            List<DtFile> files = dtFileMapper.queryByFileids(fileids);
            Map<String,String> filemap = new HashMap<>();
            if(!files.isEmpty()){
                for (DtFile file : files) {
                    filemap.put(String.valueOf(file.getFileId()),file.getUrl());
                }
            }

            list.forEach(coach -> {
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

        return list;
    }

    /**
     * 新增教练员转入信息
     *
     * @param dtTransferCoach 教练员转入信息
     * @return 结果
     */
    @Override
    public int insertDtTransferCoach(DtTransferCoach dtTransferCoach) {
        return dtTransferCoachMapper.insertDtTransferCoach(dtTransferCoach);
    }

    /**
     * 修改教练员转入信息
     *
     * @param dtTransferCoach 教练员转入信息
     * @return 结果
     */
    @Override
    public int updateDtTransferCoach(DtTransferCoach dtTransferCoach) {
        return dtTransferCoachMapper.updateDtTransferCoach(dtTransferCoach);
    }

    /**
     * 批量删除教练员转入信息
     *
     * @param ids 需要删除的教练员转入信息主键
     * @return 结果
     */
    @Override
    public int deleteDtTransferCoachByIds(String ids) {
        return dtTransferCoachMapper.deleteDtTransferCoachByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除教练员转入信息信息
     *
     * @param id 教练员转入信息主键
     * @return 结果
     */
    @Override
    public int deleteDtTransferCoachById(Long id) {
        return dtTransferCoachMapper.deleteDtTransferCoachById(id);
    }
}
