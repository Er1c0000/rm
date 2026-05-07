package top.rangming.dt.module.dt.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
@FeignClient(name = "dt-server")
public interface CoachApi {
    @PostMapping("/admin-api/dt/coachApi/updateRegister")
    String updateCoach_Register(@RequestParam("id") Integer id,
                              @RequestParam("syncStatus") Integer syncStatus);
}
