package com.dtsp.monitor.data.system.pub.mapper;

import java.util.List;
import java.util.Set;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.domain.DtFile;
import org.springframework.stereotype.Repository;

/**
 * 文件Mapper接口
 *
 * @author sh
 * @date 2024-07-04
 */
@Repository
public interface DtFileMapper extends BaseMapper<DtFile>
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
     * 删除文件
     *
     * @param id 文件主键
     * @return 结果
     */
    public int deleteDtFileById(Integer id);

    /**
     * 批量删除文件
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtFileByIds(String[] ids);

    DtFile selectDtFileByFilId(Long fileId);

    List<DtFile> queryByFileids(Set<String> fileids);
}