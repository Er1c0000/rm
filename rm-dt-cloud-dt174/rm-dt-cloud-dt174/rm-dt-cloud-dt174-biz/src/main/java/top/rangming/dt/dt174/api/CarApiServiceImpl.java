package top.rangming.dt.dt174.api;

import top.rangming.dt.dt174.dal.mysql.car.CarMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import javax.annotation.Resource;

@Slf4j
@Service
public class CarApiServiceImpl implements CarApi{
    @Resource
    private CarMapper  carMapper;

    @Override
    public String updateCar_Register(@RequestParam("id") Integer id,
                                        @RequestParam("syncStatus") Integer syncStatus) {
        log.info(String.valueOf(id));
        log.info(String.valueOf(syncStatus));
        // 选择性更新单个字段
        carMapper.updateCar_Register(id, syncStatus);
        log.info("更新成功");
        return "OK";
    }
}
