package top.rangming.dt.module.dt.controller.admin.coach;

import top.rangming.dt.module.dt.api.CoachApiServiceImpl;
import top.rangming.dt.module.dt.api.SchoolApiServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@Slf4j
@RestController
@RequestMapping("/dt168/coachApi")
public class CoachApiController {
    @Resource
    private CoachApiServiceImpl coachApiService;

    @PostMapping("/updateRegister")
    public String updateCoachRegister(@RequestParam("id") Integer id,
                                       @RequestParam("syncStatus") Integer syncStatus) {
        log.info("收到更新请求：coachId={}, syncStatus={}", id, syncStatus);
        coachApiService.updateCoach_Register(id,syncStatus);
        log.info("跨模块调用成功，监听器，成功调用dt模块");
        return "OK";
    }
}
