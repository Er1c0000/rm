package top.rangming.dt.module.dt.controller.admin.car;

import top.rangming.dt.module.dt.api.CarApiServiceImpl;
import top.rangming.dt.module.dt.api.SchoolApiServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@Slf4j
@RestController
@RequestMapping("/dt168/carApi")
public class CarApiController {
    @Resource
    private CarApiServiceImpl carApiService;

    @PostMapping("/updateRegister")
    public String updateCarRegister(@RequestParam("id") Integer id,
                                       @RequestParam("syncStatus") Integer syncStatus) {
        log.info("收到更新请求：carId={}, syncStatus={}", id, syncStatus);
        carApiService.updateCar_Register(id,syncStatus);
        log.info("跨模块调用成功，监听器，成功调用dt模块");
        return "OK";
    }
}
