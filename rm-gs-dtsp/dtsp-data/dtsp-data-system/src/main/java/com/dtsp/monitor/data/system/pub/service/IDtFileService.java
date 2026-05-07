package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.domain.DtFile;

import java.util.List;
import java.util.Set;

/**
 * 车辆信息Service接口
 *
 * @author sh
 * @date 2024-06-24
 */
public interface IDtFileService extends IService<DtFile>
{
    /**
     * 查询文件
     *
     * @param id 文件主键
     * @return 文件
     */
    public DtFile selectDtFileById(Integer id);

    /**
     * 查询文件列表
     *
     * @param dtFile 文件
     * @return 文件集合
     */
    public List<DtFile> selectDtFileList(DtFile dtFile);

    /**
     * 新增文件
     *
     * @param dtFile 文件
     * @return 结果
     */
    public int insertDtFile(DtFile dtFile);

    /**
     * 修改文件
     *
     * @param dtFile 文件
     * @return 结果
     */
    public int updateDtFile(DtFile dtFile);

    /**
     * 批量删除文件
     *
     * @param ids 需要删除的文件主键集合
     * @return 结果
     */
    public int deleteDtFileByIds(String ids);

    /**
     * 删除文件信息
     *
     * @param id 文件主键
     * @return 结果
     */
    public int deleteDtFileById(Integer id);

    /**
     * 查询文件
     *
     * @param fileId 文件主键
     * @return 文件
     */
    public DtFile selectDtFileByFilId(Long fileId);

    List<DtFile> queryByFileids(Set<String> fileids);
}