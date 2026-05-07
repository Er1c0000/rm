package com.dtsp.monitor.data.system.pub.mapper;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtCoachCertificate;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 教练员执教卡Mapper接口
 * 
 * @author sh
 * @date 2024-12-29
 */
public interface DtCoachCertificateMapper extends BaseMapper<DtCoachCertificate>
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
     * 删除教练员执教卡
     * 
     * @param id 教练员执教卡主键
     * @return 结果
     */
    public int deleteDtCoachCertificateById(Long id);

    /**
     * 批量删除教练员执教卡
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtCoachCertificateByIds(String[] ids);
}
