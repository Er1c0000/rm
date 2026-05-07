package top.rangming.nrv.module.nrv.admin.dal.mysql.ops;

import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.bean.ops.InfoDriverBean;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.ops.BaseInfoDriver;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
@DS("nrvsp")
public interface BaseInfoDriverMapper extends BaseMapperX<BaseInfoDriver> {
    List<Map<String, Object>> getMapByItem(Page var1, @Param("item") InfoDriverBean var2);

    Integer getDriverCounts(@Param("item") InfoDriverBean var1);

    List<Map<String, Object>> getListMapByItem(Page var1, InfoDriverBean var2);

    void updateDriverAllowType();
}
