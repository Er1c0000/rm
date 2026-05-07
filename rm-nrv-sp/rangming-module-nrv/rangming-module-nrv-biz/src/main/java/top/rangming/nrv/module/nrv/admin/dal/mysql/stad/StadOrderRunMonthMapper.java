package top.rangming.nrv.module.nrv.admin.dal.mysql.stad;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
@DS("nrvsp")
public interface StadOrderRunMonthMapper {
    @MapKey("date")
    List<Map<String, Object>> selectByDistractCodeAndCompanyIdAndAllowType(@Param("distractCodes") String distractCodes,
                                                                           @Param("companyId") String companyId,
                                                                           @Param("allowType") Integer allowType);
}
