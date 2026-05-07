package top.rangming.gs.dttrr.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;
import top.rangming.gs.dttrr.dal.dataobject.DtTeachRecord;
import top.rangming.gs.dttrr.vo.student.DtTeachRecordQuery;
import top.rangming.gs.dttrr.vo.student.DtTeachRecordResponse;

import java.util.List;

/**
 * 学员电子教学日志Mapper接口
 * 
 * @author sh
 * @date 2024-07-13
 */
@Mapper
public interface DtTeachRecordMapper extends BaseMapper<DtTeachRecord>
{
    /**
     * 查询学员电子教学日志
     * 
     * @param id 学员电子教学日志主键
     * @return 学员电子教学日志
     */
    public DtTeachRecord selectDtTeachRecordById(Long id);

    /**
     * 查询学员电子教学日志列表
     * 
     * @param dtTeachRecord 学员电子教学日志
     * @return 学员电子教学日志集合
     */
    public List<DtTeachRecord> selectDtTeachRecordList(DtTeachRecord dtTeachRecord);

    /**
     * 新增学员电子教学日志
     * 
     * @param dtTeachRecord 学员电子教学日志
     * @return 结果
     */
    public int insertDtTeachRecord(DtTeachRecord dtTeachRecord);

    /**
     * 修改学员电子教学日志
     * 
     * @param dtTeachRecord 学员电子教学日志
     * @return 结果
     */
    public int updateDtTeachRecord(DtTeachRecord dtTeachRecord);

    /**
     * 删除学员电子教学日志
     * 
     * @param id 学员电子教学日志主键
     * @return 结果
     */
    public int deleteDtTeachRecordById(Long id);

    /**
     * 批量删除学员电子教学日志
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtTeachRecordByIds(String[] ids);

    /**
     * 查询学员电子教学日志
     *
     * @param dtTeachRecord 学员电子教学日志主键
     * @return 学员电子教学日志
     */
    DtTeachRecord selectDtTeachRecord(DtTeachRecordQuery dtTeachRecord);

    List<DtTeachRecordResponse> selectTeachRecordList(DtTeachRecordQuery dtTeachRecord);
}
