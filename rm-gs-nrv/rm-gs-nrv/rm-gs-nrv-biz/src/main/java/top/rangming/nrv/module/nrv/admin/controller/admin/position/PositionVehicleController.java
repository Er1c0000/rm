package top.rangming.nrv.module.nrv.admin.controller.admin.position;

import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.web.bind.annotation.*;
import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import top.rangming.nrv.module.nrv.admin.controller.admin.position.vo.PositionVehicleReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.position.vo.PositionVehicleRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.position.vo.PositionVehicleTraceReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.position.vo.PositionVehicleTraceRespVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.position.PositionVehicleTraceDO;
import top.rangming.nrv.module.nrv.admin.service.position.PositionVehicleService;
import top.rangming.nrv.module.nrv.admin.service.position.PositionVehicleTraceService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;

import java.util.List;
import java.util.stream.Collectors;

import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/nrv/position/vehicle")
public class PositionVehicleController {
    
    @Resource
    private PositionVehicleService positionVehicleService;
    @Resource
    private PositionVehicleTraceService positionVehicleTraceService;


    @PostMapping("/page")
    @PermitAll
    public CommonResult<PageResult<PositionVehicleRespVO>> page(PositionVehicleReqVO reqVO) {
        return success(BeanUtils.toBean(positionVehicleService.page(reqVO), PositionVehicleRespVO.class));
    }
    

    @GetMapping("/get-position")
    @PermitAll
    public CommonResult<PositionVehicleRespVO> getPositionByVehicleNo(@RequestParam String vehicleNo) {
        return success(BeanUtils.toBean(positionVehicleService.getPositionByVehicleNo(vehicleNo), PositionVehicleRespVO.class));
    }

    @GetMapping("/get-trace")
    @PermitAll
    public CommonResult<List<PositionVehicleTraceRespVO>> getTraceByVehicleNo(PositionVehicleTraceReqVO reqVO) {
        // 调用 Service 获取 DO 列表
        List<PositionVehicleTraceDO> traceDOList = positionVehicleTraceService.getTraceByVehicleNo(reqVO);

        // 手动转换为 VO 列表
        List<PositionVehicleTraceRespVO> respVOList = traceDOList.stream()
                .map(this::convertToRespVO)
                .collect(Collectors.toList());

        return success(respVOList);
    }

    /**
     * 转换 DO 到 RespVO
     */
    private PositionVehicleTraceRespVO convertToRespVO(PositionVehicleTraceDO traceDO) {
        // 先用 BeanUtils 转换基本字段
        PositionVehicleTraceRespVO respVO = BeanUtils.toBean(traceDO, PositionVehicleTraceRespVO.class);

        // 手动处理经纬度转换为 GeoJsonPoint
        if (traceDO.getLongitude() != null && traceDO.getLatitude() != null) {
            double lon = traceDO.getLongitude() / 1000000.0;
            double lat = traceDO.getLatitude() / 1000000.0;

            respVO.setPosition(new GeoJsonPoint(lon, lat));
        }
        return respVO;
    }
}
