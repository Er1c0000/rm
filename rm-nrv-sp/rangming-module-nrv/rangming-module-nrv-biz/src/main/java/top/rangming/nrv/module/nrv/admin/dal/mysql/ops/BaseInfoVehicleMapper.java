package top.rangming.nrv.module.nrv.admin.dal.mysql.ops;

import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.bean.ops.InfoVehicleBean;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.ops.BaseInfoVehicle;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
@DS("nrvsp")
public interface BaseInfoVehicleMapper extends BaseMapperX<BaseInfoVehicle> {
    List<Map<String, Object>> getMapByItem(Page var1, @Param("item") InfoVehicleBean var2);

    Integer getVehicleCounts(@Param("item") InfoVehicleBean var1);

    Long countByCompanyId(@Param("companyId") String var1);

    List<Map<String, Object>> countCompanyVehicle();

    List<Map<String, Object>> getListMapByItem(Page var1, InfoVehicleBean var2);

    void updateVehicleAllowType();
}

