package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.domain.DtTransferCoach;

import java.util.List;

public interface IDtTransferCoachService extends IService<DtTransferCoach> {
    /**
     * 查询教练员转入信息
     *
     * @param id 教练员转入信息主键
     * @return 教练员转入信息
     */
    DtTransferCoach selectDtTransferCoachById(Long id);

    /**
     * 查询教练员转入信息列表
     *
     * @param dtTransferCoach 教练员转入信息
     * @return 教练员转入信息集合
     */
    List<DtTransferCoach> selectDtTransferCoachList(DtTransferCoach dtTransferCoach);

    /**
     * 新增教练员转入信息
     *
     * @param dtTransferCoach 教练员转入信息
     * @return 结果
     */
    int insertDtTransferCoach(DtTransferCoach dtTransferCoach);

    /**
     * 修改教练员转入信息
     *
     * @param dtTransferCoach 教练员转入信息
     * @return 结果
     */
    int updateDtTransferCoach(DtTransferCoach dtTransferCoach);

    /**
     * 批量删除教练员转入信息
     *
     * @param ids 需要删除的教练员转入信息主键集合
     * @return 结果
     */
    int deleteDtTransferCoachByIds(String ids);

    /**
     * 删除教练员转入信息信息
     *
     * @param id 教练员转入信息主键
     * @return 结果
     */
    int deleteDtTransferCoachById(Long id);
}
