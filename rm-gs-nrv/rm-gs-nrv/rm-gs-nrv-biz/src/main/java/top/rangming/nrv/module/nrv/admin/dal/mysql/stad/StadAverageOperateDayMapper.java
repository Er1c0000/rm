package top.rangming.nrv.module.nrv.admin.dal.mysql.stad;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stad.StadAverageOperateDayDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stad.StadMonthlyOperateDO;

import java.util.List;
import java.util.Map;

@Mapper
@DS("nrvsp")
public interface StadAverageOperateDayMapper {

    @MapKey("date")
    List<StadAverageOperateDayDO> getOperateDistribution(@Param("address") String address, @Param("companyId") String companyId, @Param("type") Integer type);

    @MapKey("date")
    List<StadMonthlyOperateDO> getOperateDistributionByMonth(@Param("address") String address, @Param("companyId") String companyId, @Param("type") Integer type);
}
