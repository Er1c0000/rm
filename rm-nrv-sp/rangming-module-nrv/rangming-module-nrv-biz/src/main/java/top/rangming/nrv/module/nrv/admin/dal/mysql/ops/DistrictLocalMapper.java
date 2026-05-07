package top.rangming.nrv.module.nrv.admin.dal.mysql.ops;

import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.ops.DistrictLocal;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
@DS("nrvsp")
public interface DistrictLocalMapper extends BaseMapperX<DistrictLocal> {
    String selectChildrenIds(@Param("address") String var1);

    List<Map<String, Object>> selectChildren(@Param("ids") String var1);

    List<String> getChildCodes(@Param("codes") String var1);

    List<Map<String, String>> getDistractMap(@Param("address") String var1, @Param("type") Integer var2);

    List<String> selectAllChildList(@Param("ids") String var1);

    String getDistractName(@Param("childCode") String var1);
}
