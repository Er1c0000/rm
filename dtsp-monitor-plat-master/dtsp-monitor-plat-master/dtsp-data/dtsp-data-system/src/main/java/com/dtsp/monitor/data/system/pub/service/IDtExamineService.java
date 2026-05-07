package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.Vo.CheckTotalVo;
import com.dtsp.monitor.data.system.pub.domain.DtExamine;

import java.util.List;

/**
 * 考核员信息Service接口
 *
 * @author sh
 * @date 2024-06-24
 */
public interface IDtExamineService extends IService<DtExamine> {
    /**
     * 查询考核员信息
     *
     * @param id 考核员信息主键
     * @return 考核员信息
     */
    DtExamine selectDtExamineById(Integer id);

    /**
     * 查询考核员信息列表
     *
     * @param dtExamine 考核员信息
     * @return 考核员信息集合
     */
    List<DtExamine> selectDtExamineList(DtExamine dtExamine);

    /**
     * 新增考核员信息
     *
     * @param dtExamine 考核员信息
     * @return 结果
     */
    int insertDtExamine(DtExamine dtExamine);

    /**
     * 修改考核员信息
     *
     * @param dtExamine 考核员信息
     * @return 结果
     */
    int updateDtExamine(DtExamine dtExamine);

    /**
     * 批量删除考核员信息
     *
     * @param ids 需要删除的考核员信息主键集合
     * @return 结果
     */
    int deleteDtExamineByIds(String ids);

    /**
     * 删除考核员信息信息
     *
     * @param id 考核员信息主键
     * @return 结果
     */
    int deleteDtExamineById(Integer id);

    DtExamine queryByIdcard(String idcard);

    DtExamine queryByExamnum(String examnum);

    /**
     * 统计待审核/今日审核数据
     *
     * @return 结果
     */
    CheckTotalVo checkTotalByDistrict();

}
