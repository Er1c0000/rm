package top.rangming.nrv.module.nrv.admin.dal.mysql.contrast;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.DriverCompareLicenseSaveReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.VehicleCompareNoPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.VehicleCompareNoSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.VehicleCompareNoDO;

import java.util.Collections;
import java.util.List;

/**
 * 车辆信息有无统计 Mapper
 *
 * @author 让明开发
 */
@DS("nrvgs")
@Mapper
public interface VehicleCompareNoMapper extends BaseMapperX<VehicleCompareNoDO> {

    default PageResult<VehicleCompareNoDO> selectPage(VehicleCompareNoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<VehicleCompareNoDO>()
                .eqIfPresent(VehicleCompareNoDO::getVehicleNo, reqVO.getVehicleNo())
                .eqIfPresent(VehicleCompareNoDO::getResultCode, reqVO.getResultCode())
                .eqIfPresent(VehicleCompareNoDO::getHasQualification, reqVO.getHasQualification())
                .betweenIfPresent(VehicleCompareNoDO::getUpdateTime, reqVO.getBetweenTime())
                .orderByDesc(VehicleCompareNoDO::getUpdateTime));
    }

    // 查询是否存在
    @Select("SELECT * FROM rm_gs_nrv171.nrv_vehicle_compare_no WHERE vehicle_no = #{vehicleNo} LIMIT 1")
    VehicleCompareNoDO selectByVehicleNo(String vehicleNo);

    // 2. 插入新记录
    @Insert("INSERT INTO rm_gs_nrv171.nrv_vehicle_compare_no (vehicle_no, result_code, has_qualification) " +
            "VALUES (#{vehicleNo}, #{resultCode}, #{hasQualification})")
    int insertDo(VehicleCompareNoSaveReqVO bean);

    // 3. 更新记录
    @Update("UPDATE rm_gs_nrv171.nrv_vehicle_compare_no SET result_code = #{resultCode}, has_qualification = #{hasQualification} " +
            "WHERE vehicle_no = #{vehicleNo}")
    int updateByVehicleNo(VehicleCompareNoSaveReqVO bean);

    // 批量查询机动车资质状态
    default List<VehicleCompareNoDO> selectByVehicleNos(List<String> vehicleNos) {
        if (vehicleNos == null || vehicleNos.isEmpty()) {
            return Collections.emptyList();
        }
        return selectList("vehicle_no", vehicleNos);
    }
}