package top.rangming.nrv.module.nrv.admin.dal.mysql.stad;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadOrderRunRespVO;

import java.util.List;
import java.util.Map;

@Mapper
@DS("nrvsp")
public interface StadOrderRunDayMapper {

    @MapKey("month")
    List<Map<String, Object>> selectByDistractCodeAndCompanyIdAndAllowType(@Param("distractCodes") String distractCodes,
                                                                           @Param("companyId") String companyId,
                                                                           @Param("allowType") Integer allowType);
//    日订单排名
    @MapKey("companyId")
    List<Map<String, Object>> dayOrderRank();


    @MapKey("date")
    Map<String, Object> OrderLastMonth();
}
