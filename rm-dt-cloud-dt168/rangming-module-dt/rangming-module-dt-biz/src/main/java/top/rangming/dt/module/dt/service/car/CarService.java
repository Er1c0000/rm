package top.rangming.dt.module.dt.service.car;

import java.util.*;
import javax.validation.*;
import top.rangming.dt.module.dt.controller.admin.car.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.car.CarDO;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.pojo.PageParam;

/**
 * 车辆信息 Service 接口
 *
 * @author KB
 */
public interface CarService {

    /**
     * 创建车辆信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createCar(@Valid CarSaveReqVO createReqVO);

    /**
     * 更新车辆信息
     *
     * @param updateReqVO 更新信息
     */
    void updateCar(@Valid CarSaveReqVO updateReqVO);

    /**
     * 删除车辆信息
     *
     * @param id 编号
     */
    void deleteCar(Integer id);

    /**
     * 获得车辆信息
     *
     * @param id 编号
     * @return 车辆信息
     */
    CarDO getCar(Integer id);

    /**
     * 获得车辆信息分页
     *
     * @param pageReqVO 分页查询
     * @return 车辆信息分页
     */
    PageResult<CarDO> getCarPage(CarPageReqVO pageReqVO);

    Long countAllCars(String[] creditcodeArray);

    Integer getCarByCreditCodeAndLicnum(String creditcode, String licnum);
}