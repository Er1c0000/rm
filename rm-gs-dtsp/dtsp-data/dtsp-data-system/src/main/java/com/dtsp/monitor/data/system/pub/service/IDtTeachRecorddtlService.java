package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachRecordDtlQuery;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachRecordDtlResponse;
import com.dtsp.monitor.data.system.pub.domain.DtTeachRecorddtl;

import java.net.URISyntaxException;
import java.util.List;

public interface IDtTeachRecorddtlService extends IService<DtTeachRecorddtl> {
    /**
     * 查询学员电子教学日志详情
     *
     * @param id 学员电子教学日志详情主键
     * @return 学员电子教学日志详情
     */
    public DtTeachRecorddtl selectDtTeachRecorddtlById(Long id);

    /**
     * 查询学员电子教学日志详情列表
     *
     * @param dtTeachRecorddtl 学员电子教学日志详情
     * @return 学员电子教学日志详情集合
     */
    public List<DtTeachRecorddtl> selectDtTeachRecorddtlList(DtTeachRecorddtl dtTeachRecorddtl);

    /**
     * 新增学员电子教学日志详情
     *
     * @param dtTeachRecorddtl 学员电子教学日志详情
     * @return 结果
     */
    public int insertDtTeachRecorddtl(DtTeachRecorddtl dtTeachRecorddtl);

    /**
     * 修改学员电子教学日志详情
     *
     * @param dtTeachRecorddtl 学员电子教学日志详情
     * @return 结果
     */
    public int updateDtTeachRecorddtl(DtTeachRecorddtl dtTeachRecorddtl);

    /**
     * 批量删除学员电子教学日志详情
     *
     * @param ids 需要删除的学员电子教学日志详情主键集合
     * @return 结果
     */
    public int deleteDtTeachRecorddtlByIds(String ids);

    /**
     * 删除学员电子教学日志详情信息
     *
     * @param id 学员电子教学日志详情主键
     * @return 结果
     */
    public int deleteDtTeachRecorddtlById(Long id);

    /**
     * 查询学员电子教学日志详情列表
     *
     * @param stunum
     * @param recnums
     * @return
     */
    public List<DtTeachRecorddtl> queryTeachRecorddtlList(String stunum, List<String> recnums);

    /**
     * 系统自动处理电子日志
     *
     * @param dtl
     */
    void executeTeachRecorddtl(DtTeachRecorddtl dtl) throws URISyntaxException;

    /**
     * 查询学员电子教学日志详情列表
     *
     * @param dtTeachRecorddtl 学员电子教学日志详情
     * @return 学员电子教学日志详情集合
     */
    List<DtTeachRecordDtlResponse> selectTeachRecorddtlList(DtTeachRecordDtlQuery dtTeachRecorddtl);

    /**
     * 查询学员电子教学日志详情
     *
     * @param id 学员电子教学日志详情主键
     * @return 学员电子教学日志详情
     */
    DtTeachRecordDtlResponse queryDtTeachRecorddtlById(Long id);

    /**
     * 人工审核电子日志
     * @param dtl
     */
    void checkDtTeachRecorddtl(Integer type, DtTeachRecorddtl dtl);

}
