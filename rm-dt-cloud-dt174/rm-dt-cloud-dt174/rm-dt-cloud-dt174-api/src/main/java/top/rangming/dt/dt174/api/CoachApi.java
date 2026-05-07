package top.rangming.dt.dt174.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
@FeignClient(name = "dt169-server")
public interface CoachApi {
    @PostMapping("/admin-api/dt169/coachApi/updateRegister")
    String updateCoach_Register(@RequestParam("id") Integer id,
                              @RequestParam("syncStatus") Integer syncStatus);
}
