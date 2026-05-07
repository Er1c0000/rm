package com.dtsp.monitor.data.system.pub.service;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtCoachCertificate;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 教练员执教卡Service接口
 * 
 * @author sh
 * @date 2024-12-29
 */
public interface IDtCoachCertificateService extends IService<DtCoachCertificate>
{
    /**
     * 查询教练员执教卡
     * 
     * @param id 教练员执教卡主键
     * @return 教练员执教卡
     */
    public DtCoachCertificate selectDtCoachCertificateById(Long id);

    /**
     * 查询教练员执教卡列表
     * 
     * @param dtCoachCertificate 教练员执教卡
     * @return 教练员执教卡集合
     */
    public List<DtCoachCertificate> selectDtCoachCertificateList(DtCoachCertificate dtCoachCertificate);

    /**
     * 新增教练员执教卡
     * 
     * @param dtCoachCertificate 教练员执教卡
     * @return 结果
     */
    public int insertDtCoachCertificate(DtCoachCertificate dtCoachCertificate);

    /**
     * 修改教练员执教卡
     * 
     * @param dtCoachCertificate 教练员执教卡
     * @return 结果
     */
    public int updateDtCoachCertificate(DtCoachCertificate dtCoachCertificate);

    /**
     * 批量删除教练员执教卡
     * 
     * @param ids 需要删除的教练员执教卡主键集合
     * @return 结果
     */
    public int deleteDtCoachCertificateByIds(String ids);

    /**
     * 删除教练员执教卡信息
     * 
     * @param id 教练员执教卡主键
     * @return 结果
     */
    public int deleteDtCoachCertificateById(Long id);
}
