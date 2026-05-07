package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.*;
import java.util.stream.Collectors;

import com.dtsp.monitor.data.system.pub.domain.DtCoach;
import com.dtsp.monitor.data.system.pub.domain.DtFile;
import com.dtsp.monitor.data.system.pub.mapper.DtCoachMapper;
import com.dtsp.monitor.data.system.pub.mapper.DtFileMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.mapper.DtCoachCertificateMapper;
import com.dtsp.monitor.data.system.pub.domain.DtCoachCertificate;
import com.dtsp.monitor.data.system.pub.service.IDtCoachCertificateService;
import com.dtsp.monitor.base.common.core.text.Convert;

/**
 * 教练员执教卡Service业务层处理
 * 
 * @author sh
 * @date 2024-12-29
 */
@Service
public class DtCoachCertificateServiceImpl extends ServiceImpl<DtCoachCertificateMapper, DtCoachCertificate> implements IDtCoachCertificateService
{
    @Autowired
    private DtCoachCertificateMapper dtCoachCertificateMapper;
    @Autowired
    private DtCoachMapper dtCoachMapper;
    @Autowired
    private DtFileMapper dtFileMapper;
    /**
     * 查询教练员执教卡
     * 
     * @param id 教练员执教卡主键
     * @return 教练员执教卡
     */
    @Override
    public DtCoachCertificate selectDtCoachCertificateById(Long id)
    {
        return dtCoachCertificateMapper.selectDtCoachCertificateById(id);
    }

    /**
     * 查询教练员执教卡列表
     * 
     * @param dtCoachCertificate 教练员执教卡
     * @return 教练员执教卡
     */
    @Override
    public List<DtCoachCertificate> selectDtCoachCertificateList(DtCoachCertificate dtCoachCertificate)
    {
        List<DtCoachCertificate> list = dtCoachCertificateMapper.selectDtCoachCertificateList(dtCoachCertificate);
        if(!list.isEmpty()){
            Set<String> idcards = list.stream()
                    .map(DtCoachCertificate::getIdcard)
                    .collect(Collectors.toCollection(HashSet::new));

            List<DtCoach> coachList = dtCoachMapper.selectCoachListByIdcards(idcards);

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
            list.forEach(certificate -> {
                System.out.println("certificate遍历："+certificate.getIdcard());
                coachList.forEach(coach -> {
                    System.out.println("coach遍历："+coach.getIdcard());
                    if(certificate.getIdcard().equals(coach.getIdcard())){
                        System.out.println("赋值............");
                        certificate.setCoachName(coach.getCoachName());
                        certificate.setSex(String.valueOf(coach.getSex()));
                        if(!files.isEmpty()){
                            if(filemap.get(coach.getPhoto()) != null){
                                certificate.setPhotourl(filemap.get(coach.getPhoto()));
                            }else{
                                certificate.setPhotourl(coach.getPhoto());
                            }
                        }else{
                            certificate.setPhotourl(coach.getPhoto());
                        }
                    }

                });
            });

        }

        return list;
    }

    /**
     * 新增教练员执教卡
     * 
     * @param dtCoachCertificate 教练员执教卡
     * @return 结果
     */
    @Override
    public int insertDtCoachCertificate(DtCoachCertificate dtCoachCertificate)
    {
        return dtCoachCertificateMapper.insertDtCoachCertificate(dtCoachCertificate);
    }

    /**
     * 修改教练员执教卡
     * 
     * @param dtCoachCertificate 教练员执教卡
     * @return 结果
     */
    @Override
    public int updateDtCoachCertificate(DtCoachCertificate dtCoachCertificate)
    {
        return dtCoachCertificateMapper.updateDtCoachCertificate(dtCoachCertificate);
    }

    /**
     * 批量删除教练员执教卡
     * 
     * @param ids 需要删除的教练员执教卡主键
     * @return 结果
     */
    @Override
    public int deleteDtCoachCertificateByIds(String ids)
    {
        return dtCoachCertificateMapper.deleteDtCoachCertificateByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除教练员执教卡信息
     * 
     * @param id 教练员执教卡主键
     * @return 结果
     */
    @Override
    public int deleteDtCoachCertificateById(Long id)
    {
        return dtCoachCertificateMapper.deleteDtCoachCertificateById(id);
    }
}
