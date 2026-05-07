package top.rangming.dt.module.dt.service.car;

import top.rangming.dt.module.dt.dal.dataobject.school.SchoolDO;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.dt.module.dt.controller.admin.car.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.car.CarDO;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.pojo.PageParam;
import top.rangming.dt.framework.common.util.object.BeanUtils;

import top.rangming.dt.module.dt.dal.mysql.car.CarMapper;

import static top.rangming.dt.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.dt.module.dt.enums.ErrorCodeConstants.*;

/**
 * 车辆信息 Service 实现类
 *
 * @author KB
 */
@Service
@Validated
@Slf4j
public class CarServiceImpl implements CarService {

    @Resource
    private CarMapper carMapper;

    @Override
    public Integer createCar(CarSaveReqVO createReqVO) {
        // 插入
        CarDO car = BeanUtils.toBean(createReqVO, CarDO.class);
        carMapper.insert(car);
        // 返回
        return car.getId();
    }

    @Override
    public void updateCar(CarSaveReqVO updateReqVO) {
        // 校验存在
        validateCarExists(updateReqVO.getId());
        // 更新
        CarDO updateObj = BeanUtils.toBean(updateReqVO, CarDO.class);
        carMapper.updateById(updateObj);
    }

    @Override
    public void deleteCar(Integer id) {
        // 校验存在
        validateCarExists(id);
        // 删除
        carMapper.deleteById(id);
    }

    private void validateCarExists(Integer id) {
        if (carMapper.selectById(id) == null) {
            throw exception(CAR_NOT_EXISTS);
        }
    }

    @Override
    public CarDO getCar(Integer id) {
        return carMapper.selectById(id);
    }

    @Override
    public PageResult<CarDO> getCarPage(CarPageReqVO pageReqVO) {
        return carMapper.selectPage(pageReqVO);
    }
    @Override
    public Long countAllCars(String[] creditcodeArray){
        QueryWrapper<CarDO> wrapper = new QueryWrapper<>();

        if (creditcodeArray != null && creditcodeArray.length > 0) {
            // 条件查询：统计inscode数组匹配的学校数量
            wrapper.in("creditcode", creditcodeArray);
        }

        // 无inscode参数或数组为空时统计所有学校
        return carMapper.selectCount(wrapper);
    }

    @Override
    public Integer getCarByCreditCodeAndLicnum(String creditcode, String licnum){
        Integer count =carMapper.countByCreditCodeAndLicensePlate(creditcode, licnum);
        log.info("校验车辆是否存在：creditcode={}, 车牌号={}, 匹配到的记录数={}",
                creditcode, licnum, count);
        return count;
    }




}