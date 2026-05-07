package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolFeerules;

import java.util.List;

public interface IDtSchoolFeerulesService extends IService<DtSchoolFeerules> {
    /**
     * 查询驾校培训收费标准
     *
     * @param id 驾校培训收费标准主键
     * @return 驾校培训收费标准
     */
    public DtSchoolFeerules selectDtSchoolFeerulesById(Long id);

    /**
     * 查询驾校培训收费标准列表
     *
     * @param dtSchoolFeerules 驾校培训收费标准
     * @return 驾校培训收费标准集合
     */
    public List<DtSchoolFeerules> selectDtSchoolFeerulesList(DtSchoolFeerules dtSchoolFeerules);

    /**
     * 新增驾校培训收费标准
     *
     * @param dtSchoolFeerules 驾校培训收费标准
     * @return 结果
     */
    public int insertDtSchoolFeerules(DtSchoolFeerules dtSchoolFeerules);

    /**
     * 修改驾校培训收费标准
     *
     * @param dtSchoolFeerules 驾校培训收费标准
     * @return 结果
     */
    public int updateDtSchoolFeerules(DtSchoolFeerules dtSchoolFeerules);

    /**
     * 批量删除驾校培训收费标准
     *
     * @param ids 需要删除的驾校培训收费标准主键集合
     * @return 结果
     */
    public int deleteDtSchoolFeerulesByIds(String ids);

    /**
     * 删除驾校培训收费标准信息
     *
     * @param id 驾校培训收费标准主键
     * @return 结果
     */
    public int deleteDtSchoolFeerulesById(Long id);

    DtSchoolFeerules queryBySeq(String inscode, String seq);
}