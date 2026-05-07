package top.rangming.gs.infra.dal.mysql.db;

import top.rangming.gs.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.gs.infra.dal.dataobject.db.DataSourceConfigDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 数据源配置 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface DataSourceConfigMapper extends BaseMapperX<DataSourceConfigDO> {
}
