package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.Vo.CheckTotalVo;
import com.dtsp.monitor.data.system.pub.domain.DtSecurity;

import java.util.List;

/**
 * 安全员Service接口
 *
 * @author sh
 * @date 2024-06-24
 */
public interface IDtSecurityService extends IService<DtSecurity> {
    /**
     * 查询安全员
     *
     * @param id 安全员主键
     * @return 安全员
     */
    DtSecurity selectDtSecurityById(Long id);

    /**
     * 查询安全员列表
     *
     * @param dtSecurity 安全员
     * @return 安全员集合
     */
    List<DtSecurity> selectDtSecurityList(DtSecurity dtSecurity);

    /**
     * 新增安全员
     *
     * @param dtSecurity 安全员
     * @return 结果
     */
    int insertDtSecurity(DtSecurity dtSecurity);

    /**
     * 修改安全员
     *
     * @param dtSecurity 安全员
     * @return 结果
     */
    int updateDtSecurity(DtSecurity dtSecurity);

    /**
     * 批量删除安全员
     *
     * @param ids 需要删除的安全员主键集合
     * @return 结果
     */
    int deleteDtSecurityByIds(String ids);

    /**
     * 删除安全员信息
     *
     * @param id 安全员主键
     * @return 结果
     */
    int deleteDtSecurityById(Integer id);

    DtSecurity queryByIdcard(String idcard);

    DtSecurity queryBySecunum(String secunum);


    /**
     * 统计待审核/今日审核数据
     *
     * @return 结果
     */
    CheckTotalVo checkTotalByDistrict();

}
