package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.Vo.CheckTotalVo;
import com.dtsp.monitor.data.system.pub.Vo.RealCntVo;
import com.dtsp.monitor.data.system.pub.domain.DtCoach;

import java.util.List;

/**
 * @Author tzy
 * @Date: 2024-6-23
 * @Description:
 */
public interface IDtCoachService extends IService<DtCoach> {


    DtCoach queryByCoachnum(String coachnum);

    DtCoach queryByIdcard(String idcard);

    /**
     * 查询教练信息
     *
     * @param id 教练信息主键
     * @return 教练信息
     */
    DtCoach selectDtCoachById(Long id);

    /**
     * 查询教练信息列表
     *
     * @param dtCoach 教练信息
     * @return 教练信息集合
     */
    List<DtCoach> selectDtCoachList(DtCoach dtCoach);

    /**
     * 新增教练信息
     *
     * @param dtCoach 教练信息
     * @return 结果
     */
    int insertDtCoach(DtCoach dtCoach);

    /**
     * 修改教练信息
     *
     * @param dtCoach 教练信息
     * @return 结果
     */
    int updateDtCoach(DtCoach dtCoach);

    /**
     * 批量删除教练信息
     *
     * @param ids 需要删除的教练信息主键集合
     * @return 结果
     */
    int deleteDtCoachByIds(String ids);

    /**
     * 删除教练信息信息
     *
     * @param id 教练信息主键
     * @return 结果
     */
    int deleteDtCoachById(Integer id);

    int changeBusistatus(DtCoach dtCoach);

    /**
     * 统计教练员数量
     *
     */
    int calCoachCnt(List<Long> jurids,List<Long> schoolids);
    /**
     * 统计区域教练员数量
     *
     * @return 结果
     */
    List<RealCntVo> calCoachCntByDistrict();

    List<DtCoach> queryDtCoachList(DtCoach dtCoach);

    /**
     * 更新姓名拼音
     * @param list
     */
    void createNamePy(List<DtCoach> list);

    /**
     * 统计待审核/今日审核数据
     *
     * @return 结果
     */
    CheckTotalVo checkTotalByDistrict();
}
