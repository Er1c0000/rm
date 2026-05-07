package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.domain.DtFile;
import com.dtsp.monitor.data.system.pub.mapper.DtFileMapper;
import com.dtsp.monitor.data.system.pub.service.IDtFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Set;

@Service
public class DtFileServiceImpl extends ServiceImpl<DtFileMapper, DtFile> implements IDtFileService {
    @Autowired
    private DtFileMapper dtFileMapper;

    /**
     * 查询文件
     *
     * @param id 文件主键
     * @return 文件
     */
    @Override
    public DtFile selectDtFileById(Integer id) {
        return dtFileMapper.selectDtFileById(id);
    }

    /**
     * 查询文件列表
     *
     * @param dtFile 文件
     * @return 文件
     */
    @Override
    public List<DtFile> selectDtFileList(DtFile dtFile) {
        return dtFileMapper.selectDtFileList(dtFile);
    }

    /**
     * 新增文件
     *
     * @param dtFile 文件
     * @return 结果
     */
    @Override
    public int insertDtFile(DtFile dtFile) {
        return dtFileMapper.insertDtFile(dtFile);
    }

    /**
     * 修改文件
     *
     * @param dtFile 文件
     * @return 结果
     */
    @Override
    public int updateDtFile(DtFile dtFile) {
        return dtFileMapper.updateDtFile(dtFile);
    }

    /**
     * 批量删除文件
     *
     * @param ids 需要删除的文件主键
     * @return 结果
     */
    @Override
    public int deleteDtFileByIds(String ids) {
        return dtFileMapper.deleteDtFileByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除文件信息
     *
     * @param id 文件主键
     * @return 结果
     */
    @Override
    public int deleteDtFileById(Integer id) {
        return dtFileMapper.deleteDtFileById(id);
    }

    @Override
    public DtFile selectDtFileByFilId(Long fileId) {
        return dtFileMapper.selectDtFileByFilId(fileId);
    }

    @Override
    public List<DtFile> queryByFileids(Set<String> fileids) {
        return dtFileMapper.queryByFileids(fileids);
    }
}
