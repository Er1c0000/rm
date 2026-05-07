package top.rangming.nrv.module.bpm.dal.mysql.copy;

import top.rangming.nrv.module.bpm.dal.dataobject.copy.BpmCopyRecord;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
@Mapper
public interface CopyRecordMapper extends BaseMapper<BpmCopyRecord> {

    // 继承BaseMapper后，无需手动编写insert方法，MyBatis-Plus会自动实现
    // 支持的核心方法：insert(T entity)、selectById(Serializable id)、selectList(Wrapper<T> queryWrapper)等

//    @Insert("INSERT INTO bpm_copy_record " +
//            "(source_tenant, target_tenant, definition_type, definition_id, definition_name, copy_time, operator) " +
//            "VALUES " +
//            "(#{sourceTenant}, #{targetTenant}, #{definitionType}, #{definitionId}, #{definitionName}, #{copyTime}, #{operator})")
//    void insertWithoutTenantId(BpmCopyRecord record);
}