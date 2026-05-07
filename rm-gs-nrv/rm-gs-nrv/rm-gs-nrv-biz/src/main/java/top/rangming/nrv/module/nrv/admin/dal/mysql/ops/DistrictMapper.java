package top.rangming.nrv.module.nrv.admin.dal.mysql.ops;

import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.ops.District;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
@DS("nrvsp")
public interface DistrictMapper extends BaseMapperX<District> {

    List<String> selectAllChildList(@Param("ids") String var1);

    List<District> selectChildByParenCode(@Param("code") String var1);

}