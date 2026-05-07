package top.rangming.nrv.module.nrv.admin.dal.mysql.stad;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mapper
@DS("nrvsp")
public interface StadOrderPayMapper {

    /**
     * 获得指定日期的出发地数据
     *
     * @param date 日期
     * @return 出发地数据
     */
    @MapKey("location")
    List<Map<String, Object>> selectDepartureByDate(@Param("date") String date);

    /**
     * 获得指定日期的目的地数据
     *
     * @param date 日期
     * @return 目的地数据
     */
    @MapKey("location")
    List<Map<String, Object>> selectDestinationByDate(@Param("date") String date);

     /**
      * 获得指定时间段的出发地数据
      *
      * @param startDate 开始日期
      * @param endDate   结束日期
      * @return 出发地数据
      */
    @MapKey("location")
    List<Map<String, Object>> selectDepartureByDateRange(@Param("startDate") String startDate, @Param("endDate") String endDate);


    /**
     * 获得指定时间段的目的地数据
     *
     * @param startDate 开始日期
     * @param endDate   结束日期
     * @return 目的地数据
     */
    @MapKey("location")
    List<Map<String, Object>> selectDestinationByDateRange(@Param("startDate") String startDate, @Param("endDate") String endDate);
}
